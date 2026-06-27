# Technical System Context: mrdoob/three.js

**Repository URL:** https://github.com/mrdoob/three.js
**Primary Language:** JavaScript
**Description:** JavaScript 3D Library.

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .editorconfig
- .gitattributes
- .github/
  - CODE_OF_CONDUCT.md
  - CONTRIBUTING.md
  - FUNDING.yml
  - ISSUE_TEMPLATE/
  - codeql-config.yml
  - pull_request_template.md
  - renovate.json
  - workflows/
- .gitignore
- LICENSE
- README.md
- SECURITY.md
- build/
  - three.cjs
  - three.core.js
  - three.core.min.js
  - three.module.js
  - three.module.min.js
  - three.tsl.js
  - three.tsl.min.js
  - three.webgpu.js
  - three.webgpu.min.js
  - three.webgpu.nodes.js
  - three.webgpu.nodes.min.js
- devtools/
  - README.md
  - background.js
  - bridge.js
  - constants.js
  - content-script.js
  - devtools.js
  - highlight.js
  - icons/
  - index.html
  - manifest.json
  - panel/
  - screenshot.png
- docs/
  - TSL.md
  - index.html
  - llms-full.txt
  - llms.txt
  - pages/
  - scenes/
  - scripts/
  - search.json
  - styles/
- editor/
  - css/
  - docs/
  - examples/
  - images/
  - index.html
  - js/
  - manifest.json
  - sw.js
- eslint.config.js
- examples/
  - css2d_label.html
  - css3d_mixed.html
  - css3d_molecules.html
  - css3d_orthographic.html
  - css3d_periodictable.html
  - css3d_sandbox.html
  - css3d_sprites.html
  - css3d_youtube.html
  - example.css
  - files.json
  - files/
  - fonts/
  - games_fps.html
  - ies/
  - index.html
  - jsm/
  - luts/
  - main.css
  - materialx/
  - misc_animation_groups.html
  - misc_animation_keys.html
  - misc_boxselection.html
  - misc_controls_arcball.html
  - misc_controls_drag.html
  - misc_controls_fly.html
  - misc_controls_map.html
  - misc_controls_orbit.html
  - misc_controls_pointerlock.html
  - misc_controls_trackball.html
  - misc_controls_transform.html
  - misc_exporter_draco.html
  - misc_exporter_exr.html
  - misc_exporter_gcode.html
  - misc_exporter_gltf.html
  - misc_exporter_ktx2.html
  - misc_exporter_obj.html
  - misc_exporter_ply.html
  - misc_exporter_stl.html
  - misc_exporter_usdz.html
  - misc_raycaster_helper.html
  - misc_uv_tests.html
  - models/
  - physics_ammo_break.html
  - physics_ammo_cloth.html
  - physics_ammo_instancing.html
  - physics_ammo_rope.html
  - physics_ammo_terrain.html
  - physics_ammo_volume.html
  - physics_jolt_instancing.html
  - physics_rapier_basic.html
  - physics_rapier_character_controller.html
  - physics_rapier_instancing.html
  - physics_rapier_joints.html
  - physics_rapier_terrain.html
  - physics_rapier_vehicle_controller.html
  - screenshots/
  - shaders/
  - sounds/
  - svg_lines.html
  - svg_sandbox.html
  - tags.json
  - textures/
  - webaudio_orientation.html
  - webaudio_sandbox.html
  - webaudio_timing.html
  - webaudio_visualizer.html
  - webgl_animation_keyframes.html
  - webgl_animation_multiple.html
  - webgl_animation_skinning_additive_blending.html
  - webgl_animation_skinning_blending.html
  - webgl_animation_skinning_ik.html
  - webgl_animation_skinning_morph.html
  - webgl_animation_walk.html
  - webgl_batch_lod_bvh.html
  - webgl_buffergeometry.html
  - webgl_buffergeometry_attributes_integer.html
  - webgl_buffergeometry_attributes_none.html
  - webgl_buffergeometry_custom_attributes_particles.html
  - webgl_buffergeometry_drawrange.html
  - webgl_buffergeometry_glbufferattribute.html
  - webgl_buffergeometry_indexed.html
  - webgl_buffergeometry_instancing.html
  - webgl_buffergeometry_instancing_billboards.html
  - webgl_buffergeometry_instancing_interleaved.html
  - webgl_buffergeometry_lines.html
  - webgl_buffergeometry_lines_indexed.html
  - webgl_buffergeometry_points.html
  - webgl_buffergeometry_points_interleaved.html
  - webgl_buffergeometry_rawshader.html
  - webgl_buffergeometry_selective_draw.html
  - webgl_buffergeometry_uint.html
  - webgl_camera.html
  - webgl_camera_array.html
  - webgl_camera_logarithmicdepthbuffer.html
  - webgl_clipculldistance.html
  - webgl_clipping.html
  - webgl_clipping_advanced.html
  - webgl_clipping_intersection.html
  - webgl_clipping_stencil.html
  - webgl_custom_attributes.html
  - webgl_custom_attributes_lines.html
  - webgl_custom_attributes_points.html
  - webgl_custom_attributes_points2.html
  - webgl_custom_attributes_points3.html
  - webgl_decals.html
  - webgl_depth_texture.html
  - webgl_effects_anaglyph.html
  - webgl_effects_ascii.html
  - webgl_effects_parallaxbarrier.html
  - webgl_effects_stereo.html
  - webgl_framebuffer_texture.html
  - webgl_furnace_test.html
  - webgl_geometries.html
  - webgl_geometry_colors.html
  - webgl_geometry_colors_lookuptable.html
  - webgl_geometry_convex.html
  - webgl_geometry_csg.html
  - webgl_geometry_cube.html
  - webgl_geometry_extrude_shapes.html
  - webgl_geometry_extrude_splines.html
  - webgl_geometry_minecraft.html
  - webgl_geometry_nurbs.html
  - webgl_geometry_shapes.html
  - webgl_geometry_spline_editor.html
  - webgl_geometry_teapot.html
  - webgl_geometry_terrain.html
  - webgl_geometry_terrain_raycast.html
  - webgl_geometry_text.html
  - webgl_geometry_text_shapes.html
  - webgl_geometry_text_stroke.html
  - webgl_gpgpu_birds.html
  - webgl_gpgpu_birds_gltf.html
  - webgl_gpgpu_protoplanet.html
  - webgl_gpgpu_water.html
  - webgl_helpers.html
  - webgl_instancing_dynamic.html
  - webgl_instancing_morph.html
  - webgl_instancing_performance.html
  - webgl_instancing_raycast.html
  - webgl_instancing_scatter.html
  - webgl_interactive_buffergeometry.html
  - webgl_interactive_cubes.html
  - webgl_interactive_cubes_gpu.html
  - webgl_interactive_cubes_ortho.html
  - webgl_interactive_lines.html
  - webgl_interactive_points.html
  - webgl_interactive_raycasting_points.html
  - webgl_interactive_voxelpainter.html
  - webgl_lensflares.html
  - webgl_lightprobe.html
  - webgl_lightprobe_cubecamera.html
  - webgl_lightprobes.html
  - webgl_lightprobes_complex.html
  - webgl_lightprobes_sponza.html
  - webgl_lights_hemisphere.html
  - webgl_lights_physical.html
  - webgl_lights_rectarealight.html
  - webgl_lights_spotlight.html
  - webgl_lights_spotlights.html
  - webgl_lines_colors.html
  - webgl_lines_dashed.html
  - webgl_lines_fat.html
  - webgl_lines_fat_raycasting.html
  - webgl_lines_fat_wireframe.html
  - webgl_loader_3dm.html
  - webgl_loader_3ds.html
  - webgl_loader_3dtiles.html
  - webgl_loader_3mf.html
  - webgl_loader_3mf_materials.html
  - webgl_loader_amf.html
  - webgl_loader_bvh.html
  - webgl_loader_collada.html
  - webgl_loader_collada_kinematics.html
  - webgl_loader_collada_skinning.html
  - webgl_loader_draco.html
  - webgl_loader_fbx.html
  - webgl_loader_fbx_nurbs.html
  - webgl_loader_gcode.html
  - webgl_loader_gltf.html
  - webgl_loader_gltf_animation_pointer.html
  - webgl_loader_gltf_anisotropy.html
  - webgl_loader_gltf_avif.html
  - webgl_loader_gltf_compressed.html
  - webgl_loader_gltf_dispersion.html
  - webgl_loader_gltf_instancing.html
  - webgl_loader_gltf_iridescence.html
  - webgl_loader_gltf_progressive_lod.html
  - webgl_loader_gltf_sheen.html
  - webgl_loader_gltf_transmission.html
  - webgl_loader_gltf_variants.html
  - webgl_loader_ifc.html
  - webgl_loader_imagebitmap.html
  - webgl_loader_kmz.html
  - webgl_loader_ldraw.html
  - webgl_loader_lwo.html
  - webgl_loader_md2.html
  - webgl_loader_md2_control.html
  - webgl_loader_mdd.html
  - webgl_loader_nrrd.html
  - webgl_loader_obj.html
  - webgl_loader_pcd.html
  - webgl_loader_pdb.html
  - webgl_loader_ply.html
  - webgl_loader_stl.html
  - webgl_loader_svg.html
  - webgl_loader_texture_dds.html
  - webgl_loader_texture_exr.html
  - webgl_loader_texture_hdr.html
  - webgl_loader_texture_ktx.html
  - webgl_loader_texture_ktx2.html
  - webgl_loader_texture_lottie.html
  - webgl_loader_texture_pvrtc.html
  - webgl_loader_texture_tga.html
  - webgl_loader_texture_tiff.html
  - webgl_loader_texture_ultrahdr.html
  - webgl_loader_ttf.html
  - webgl_loader_usdz.html
  - webgl_loader_vox.html
  - webgl_loader_vrml.html
  - webgl_loader_xyz.html
  - webgl_lod.html
  - webgl_marchingcubes.html
  - webgl_materials_alphahash.html
  - webgl_materials_blending.html
  - webgl_materials_blending_custom.html
  - webgl_materials_bumpmap.html
  - webgl_materials_car.html
  - webgl_materials_channels.html
  - webgl_materials_cubemap.html
  - webgl_materials_cubemap_dynamic.html
  - webgl_materials_cubemap_mipmaps.html
  - webgl_materials_cubemap_refraction.html
  - webgl_materials_cubemap_render_to_mipmaps.html
  - webgl_materials_displacementmap.html
  - webgl_materials_envmaps.html
  - webgl_materials_envmaps_exr.html
  - webgl_materials_envmaps_fasthdr.html
  - webgl_materials_envmaps_groundprojected.html
  - webgl_materials_envmaps_hdr.html
  - webgl_materials_matcap.html
  - webgl_materials_modified.html
  - webgl_materials_normalmap.html
  - webgl_materials_normalmap_object_space.html
  - webgl_materials_physical_clearcoat.html
  - webgl_materials_physical_transmission.html
  - webgl_materials_physical_transmission_alpha.html
  - webgl_materials_subsurface_scattering.html
  - webgl_materials_texture_anisotropy.html
  - webgl_materials_texture_canvas.html
  - webgl_materials_texture_filters.html
  - webgl_materials_texture_html.html
  - webgl_materials_texture_manualmipmap.html
  - webgl_materials_texture_partialupdate.html
  - webgl_materials_texture_rotation.html
  - webgl_materials_toon.html
  - webgl_materials_video.html
  - webgl_materials_video_webcam.html
  - webgl_materials_wireframe.html
  - webgl_math_obb.html
  - webgl_math_orientation_transform.html
  - webgl_mesh_batch.html
  - webgl_mirror.html
  - webgl_modifier_curve.html
  - webgl_modifier_curve_instanced.html
  - webgl_modifier_edgesplit.html
  - webgl_modifier_simplifier.html
  - webgl_modifier_subdivision.html
  - webgl_modifier_tessellation.html
  - webgl_morphtargets.html
  - webgl_morphtargets_face.html
  - webgl_morphtargets_horse.html
  - webgl_morphtargets_sphere.html
  - webgl_morphtargets_webcam.html
  - webgl_multiple_elements.html
  - webgl_multiple_elements_text.html
  - webgl_multiple_rendertargets.html
  - webgl_multiple_scenes_comparison.html
  - webgl_multiple_views.html
  - webgl_multisampled_renderbuffers.html
  - webgl_panorama_cube.html
  - webgl_panorama_equirectangular.html
  - webgl_performance.html
  - webgl_pmrem_cubemap.html
  - webgl_pmrem_equirectangular.html
  - webgl_pmrem_test.html
  - webgl_points_billboards.html
  - webgl_points_dynamic.html
  - webgl_points_sprites.html
  - webgl_points_waves.html
  - webgl_portal.html
  - webgl_postprocessing.html
  - webgl_postprocessing_3dlut.html
  - webgl_postprocessing_advanced.html
  - webgl_postprocessing_afterimage.html
  - webgl_postprocessing_backgrounds.html
  - webgl_postprocessing_dof.html
  - webgl_postprocessing_dof2.html
  - webgl_postprocessing_fxaa.html
  - webgl_postprocessing_glitch.html
  - webgl_postprocessing_godrays.html
  - webgl_postprocessing_gtao.html
  - webgl_postprocessing_masking.html
  - webgl_postprocessing_outline.html
  - webgl_postprocessing_pixel.html
  - webgl_postprocessing_procedural.html
  - webgl_postprocessing_rgb_halftone.html
  - webgl_postprocessing_sao.html
  - webgl_postprocessing_smaa.html
  - webgl_postprocessing_sobel.html
  - webgl_postprocessing_ssaa.html
  - webgl_postprocessing_ssao.html
  - webgl_postprocessing_ssr.html
  - webgl_postprocessing_taa.html
  - webgl_postprocessing_transition.html
  - webgl_postprocessing_unreal_bloom.html
  - webgl_postprocessing_unreal_bloom_selective.html
  - webgl_random_uv.html
  - webgl_raycaster_bvh.html
  - webgl_raycaster_sprite.html
  - webgl_raycaster_texture.html
  - webgl_read_float_buffer.html
  - webgl_refraction.html
  - webgl_renderer_pathtracer.html
  - webgl_rendertarget_texture2darray.html
  - webgl_reversed_depth_buffer.html
  - webgl_rtt.html
  - webgl_shader.html
  - webgl_shader_lava.html
  - webgl_shaders_ocean.html
  - webgl_shaders_sky.html
  - webgl_shadow_contact.html
  - webgl_shadowmap.html
  - webgl_shadowmap_csm.html
  - webgl_shadowmap_pcss.html
  - webgl_shadowmap_performance.html
  - webgl_shadowmap_pointlight.html
  - webgl_shadowmap_progressive.html
  - webgl_shadowmap_viewer.html
  - webgl_shadowmap_vsm.html
  - webgl_shadowmesh.html
  - webgl_simple_gi.html
  - webgl_sprites.html
  - webgl_test_memory.html
  - webgl_test_memory2.html
  - webgl_test_wide_gamut.html
  - webgl_texture2darray.html
  - webgl_texture2darray_compressed.html
  - webgl_texture2darray_layerupdate.html
  - webgl_texture3d.html
  - webgl_texture3d_partialupdate.html
  - webgl_tonemapping.html
  - webgl_tsl_clearcoat.html
  - webgl_tsl_instancing.html
  - webgl_tsl_shadowmap.html
  - webgl_tsl_skinning.html
  - webgl_ubo.html
  - webgl_ubo_arrays.html
  - webgl_video_kinect.html
  - webgl_video_panorama_equirectangular.html
  - webgl_volume_cloud.html
  - webgl_volume_instancing.html
  - webgl_volume_perlin.html
  - webgl_watch.html
  - webgl_worker_offscreencanvas.html
  - webgpu_animation_retargeting.html
  - webgpu_animation_retargeting_readyplayer.html
  - webgpu_backdrop.html
  - webgpu_backdrop_area.html
  - webgpu_backdrop_water.html
  - webgpu_camera.html
  - webgpu_camera_array.html
  - webgpu_camera_logarithmicdepthbuffer.html
  - webgpu_caustics.html
  - webgpu_centroid_sampling.html
  - webgpu_clearcoat.html
  - webgpu_clipping.html
  - webgpu_compile_async.html
  - webgpu_compute_audio.html
  - webgpu_compute_birds.html
  - webgpu_compute_cloth.html
  - webgpu_compute_geometry.html
  - webgpu_compute_particles.html
  - webgpu_compute_particles_fluid.html
  - webgpu_compute_particles_rain.html
  - webgpu_compute_particles_snow.html
  - webgpu_compute_points.html
  - webgpu_compute_reduce.html
  - webgpu_compute_sort_bitonic.html
  - webgpu_compute_texture.html
  - webgpu_compute_texture_3d.html
  - webgpu_compute_texture_pingpong.html
  - webgpu_compute_water.html
  - webgpu_cubemap_adjustments.html
  - webgpu_cubemap_dynamic.html
  - webgpu_cubemap_mix.html
  - webgpu_custom_fog.html
  - webgpu_custom_fog_background.html
  - webgpu_custom_fog_scattering.html
  - webgpu_depth_texture.html
  - webgpu_display_stereo.html
  - webgpu_equirectangular.html
  - webgpu_fog_height.html
  - webgpu_hdr.html
  - webgpu_instance_mesh.html
  - webgpu_instance_path.html
  - webgpu_instance_points.html
  - webgpu_instance_sprites.html
  - webgpu_instance_uniform.html
  - webgpu_instancing_morph.html
  - webgpu_layers.html
  - webgpu_lensflares.html
  - webgpu_lightprobe.html
  - webgpu_lightprobe_cubecamera.html
  - webgpu_lights_clustered.html
  - webgpu_lights_custom.html
  - webgpu_lights_dynamic.html
  - webgpu_lights_ies_spotlight.html
  - webgpu_lights_phong.html
  - webgpu_lights_physical.html
  - webgpu_lights_pointlights.html
  - webgpu_lights_projector.html
  - webgpu_lights_rectarealight.html
  - webgpu_lights_selective.html
  - webgpu_lights_spotlight.html
  - webgpu_lights_tiled.html
  - webgpu_lines_fat.html
  - webgpu_lines_fat_raycasting.html
  - webgpu_lines_fat_wireframe.html
  - webgpu_loader_gltf.html
  - webgpu_loader_gltf_anisotropy.html
  - webgpu_loader_gltf_compressed.html
  - webgpu_loader_gltf_dispersion.html
  - webgpu_loader_gltf_iridescence.html
  - webgpu_loader_gltf_sheen.html
  - webgpu_loader_gltf_transmission.html
  - webgpu_loader_materialx.html
  - webgpu_loader_texture_ktx2.html
  - webgpu_materials.html
  - webgpu_materials_alphahash.html
  - webgpu_materials_arrays.html
  - webgpu_materials_basic.html
  - webgpu_materials_cubemap_mipmaps.html
  - webgpu_materials_displacementmap.html
  - webgpu_materials_envmaps.html
  - webgpu_materials_envmaps_bpcem.html
  - webgpu_materials_lightmap.html
  - webgpu_materials_matcap.html
  - webgpu_materials_sss.html
  - webgpu_materials_texture_html.html
  - webgpu_materials_texture_manualmipmap.html
  - webgpu_materials_toon.html
  - webgpu_materials_transmission.html
  - webgpu_materials_video.html
  - webgpu_materialx_noise.html
  - webgpu_mesh_batch.html
  - webgpu_mirror.html
  - webgpu_modifier_curve.html
  - webgpu_morphtargets.html
  - webgpu_morphtargets_face.html
  - webgpu_mrt.html
  - webgpu_mrt_mask.html
  - webgpu_multiple_canvas.html
  - webgpu_multiple_elements.html
  - webgpu_multiple_rendertargets.html
  - webgpu_multiple_rendertargets_readback.html
  - webgpu_multisampled_renderbuffers.html
  - webgpu_occlusion.html
  - webgpu_ocean.html
  - webgpu_parallax_uv.html
  - webgpu_particles.html
  - webgpu_performance.html
  - webgpu_performance_renderbundle.html
  - webgpu_pmrem_cubemap.html
  - webgpu_pmrem_equirectangular.html
  - webgpu_pmrem_scene.html
  - webgpu_pmrem_test.html
  - webgpu_portal.html
  - webgpu_postprocessing.html
  - webgpu_postprocessing_3dlut.html
  - webgpu_postprocessing_afterimage.html
  - webgpu_postprocessing_anamorphic.html
  - webgpu_postprocessing_ao.html
  - webgpu_postprocessing_bloom.html
  - webgpu_postprocessing_bloom_emissive.html
  - webgpu_postprocessing_bloom_selective.html
  - webgpu_postprocessing_ca.html
  - webgpu_postprocessing_difference.html
  - webgpu_postprocessing_dof.html
  - webgpu_postprocessing_dof_basic.html
  - webgpu_postprocessing_fxaa.html
  - webgpu_postprocessing_godrays.html
  - webgpu_postprocessing_lensflare.html
  - webgpu_postprocessing_masking.html
  - webgpu_postprocessing_motion_blur.html
  - webgpu_postprocessing_outline.html
  - webgpu_postprocessing_pixel.html
  - webgpu_postprocessing_radial_blur.html
  - webgpu_postprocessing_retro.html
  - webgpu_postprocessing_smaa.html
  - webgpu_postprocessing_sobel.html
  - webgpu_postprocessing_ssaa.html
  - webgpu_postprocessing_ssgi.html
  - webgpu_postprocessing_ssgi_ballpool.html
  - webgpu_postprocessing_ssr.html
  - webgpu_postprocessing_sss.html
  - webgpu_postprocessing_traa.html
  - webgpu_postprocessing_transition.html
  - webgpu_procedural_texture.html
  - webgpu_reflection.html
  - webgpu_reflection_blurred.html
  - webgpu_reflection_roughness.html
  - webgpu_refraction.html
  - webgpu_rendertarget_2d-array_3d.html
  - webgpu_reversed_depth_buffer.html
  - webgpu_rtt.html
  - webgpu_sandbox.html
  - webgpu_shadertoy.html
  - webgpu_shadow_contact.html
  - webgpu_shadowmap.html
  - webgpu_shadowmap_array.html
  - webgpu_shadowmap_csm.html
  - webgpu_shadowmap_opacity.html
  - webgpu_shadowmap_pointlight.html
  - webgpu_shadowmap_progressive.html
  - webgpu_shadowmap_vsm.html
  - webgpu_skinning.html
  - webgpu_skinning_instancing.html
  - webgpu_skinning_points.html
  - webgpu_sky.html
  - webgpu_sprites.html
  - webgpu_storage_buffer.html
  - webgpu_struct_drawindirect.html
  - webgpu_test_memory.html
  - webgpu_texturegrad.html
  - webgpu_textures_2d-array.html
  - webgpu_textures_2d-array_compressed.html
  - webgpu_textures_anisotropy.html
  - webgpu_textures_partialupdate.html
  - webgpu_tonemapping.html
  - webgpu_tsl_angular_slicing.html
  - webgpu_tsl_compute_attractors_particles.html
  - webgpu_tsl_earth.html
  - webgpu_tsl_editor.html
  - webgpu_tsl_galaxy.html
  - webgpu_tsl_graph.html
  - webgpu_tsl_halftone.html
  - webgpu_tsl_interoperability.html
  - webgpu_tsl_procedural_terrain.html
  - webgpu_tsl_raging_sea.html
  - webgpu_tsl_transpiler.html
  - webgpu_tsl_vfx_flames.html
  - webgpu_tsl_vfx_linkedparticles.html
  - webgpu_tsl_vfx_tornado.html
  - webgpu_tsl_wood.html
  - webgpu_upscaling_fsr1.html
  - webgpu_upscaling_taau.html
  - webgpu_video_frame.html
  - webgpu_video_panorama.html
  - webgpu_volume_caustics.html
  - webgpu_volume_cloud.html
  - webgpu_volume_lighting.html
  - webgpu_volume_lighting_rectarea.html
  - webgpu_volume_lighting_traa.html
  - webgpu_volume_perlin.html
  - webgpu_water.html
  - webgpu_xr_cubes.html
  - webgpu_xr_native_layers.html
  - webgpu_xr_rollercoaster.html
  - webxr_ar_camera_access.html
  - webxr_ar_cones.html
  - webxr_ar_hittest.html
  - webxr_ar_lighting.html
  - webxr_ar_plane_detection.html
  - webxr_vr_handinput.html
  - webxr_vr_handinput_cubes.html
  - webxr_vr_handinput_pointerclick.html
  - webxr_vr_handinput_pointerdrag.html
  - webxr_vr_handinput_pressbutton.html
  - webxr_vr_handinput_profiles.html
  - webxr_vr_layers.html
  - webxr_vr_panorama.html
  - webxr_vr_panorama_depth.html
  - webxr_vr_rollercoaster.html
  - webxr_vr_sandbox.html
  - webxr_vr_teleport.html
  - webxr_vr_video.html
  - webxr_xr_ballshooter.html
  - webxr_xr_controls_transform.html
  - webxr_xr_cubes.html
  - webxr_xr_dragging.html
  - webxr_xr_dragging_custom_depth.html
  - webxr_xr_haptics.html
  - webxr_xr_marchingcubes.html
  - webxr_xr_paint.html
- files/
  - Inter-Regular.woff2
  - Inter-SemiBold.woff2
  - RobotoMono-Medium.woff2
  - RobotoMono-Regular.woff2
  - favicon.ico
  - favicon_white.ico
  - ic_arrow_drop_down_black_24dp.svg
  - ic_close_black_24dp.svg
  - ic_code_black_24dp.svg
  - ic_copy_grey_24dp.svg
  - ic_menu_black_24dp.svg
  - ic_mode_edit_black_24dp.svg
  - ic_search_black_24dp.svg
  - ic_tick_green_24dp.svg
  - icon.svg
  - main.css
- icon.png
- llms.txt
- manual/
  - 3rdparty/
  - en/
  - examples/
  - fr/
  - index.html
  - ja/
  - ko/
  - list.json
  - resources/
  - ru/
  - zh/
- package-lock.json
- package.json
- src/
  - Three.Core.js
  - Three.Legacy.js
  - Three.TSL.js
  - Three.WebGPU.Nodes.js
  - Three.WebGPU.js
  - Three.js
  - animation/
  - audio/
  - cameras/
  - constants.js
  - core/
  - extras/
  - geometries/
  - helpers/
  - lights/
  - loaders/
  - materials/
  - math/
  - nodes/
  - objects/
  - renderers/
  - scenes/
  - textures/
  - utils.js
- test/
  - e2e/
  - rollup.treeshake.config.js
  - treeshake/
  - unit/
- utils/
  - build/
  - changelog.js
  - docs/
  - generateDFGLUT.js
  - llms/
  - packLDrawModel.mjs
  - server.js
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `package.json`
```json
{
  "name": "three",
  "version": "0.184.0",
  "description": "JavaScript 3D library",
  "type": "module",
  "main": "./build/three.cjs",
  "module": "./build/three.module.js",
  "exports": {
    ".": {
      "import": "./build/three.module.js",
      "require": "./build/three.cjs"
    },
    "./examples/fonts/*": "./examples/fonts/*",
    "./examples/jsm/*": "./examples/jsm/*",
    "./addons": "./examples/jsm/Addons.js",
    "./addons/*": "./examples/jsm/*",
    "./src/*": "./src/*",
    "./webgpu": "./build/three.webgpu.js",
    "./tsl": "./build/three.tsl.js"
  },
  "repository": {
    "type": "git",
    "url": "https://github.com/mrdoob/three.js"
  },
  "sideEffects": [
    "./src/nodes/**/*"
  ],
  "files": [
    "build",
    "examples/jsm",
    "examples/fonts",
    "LICENSE",
    "package.json",
    "README.md",
    "src"
  ],
  "directories": {
    "doc": "docs",
    "example": "examples",
    "test": "test"
  },
  "browserslist": [
    "> 1%, not dead, not ie 11, not op_mini all"
  ],
  "scripts": {
    "start": "npm run dev",
    "test": "npm run lint && npm run test-unit && npm run test-unit-addons",
    "build": "rollup -c utils/build/rollup.config.js",
    "build-docs": "jsdoc -c utils/docs/jsdoc.config.json && npm run build-llms",
    "build-llms": "node utils/llms/build.js",
    "build-module": "rollup -c utils/build/rollup.config.js --configOnlyModule",
    "dev": "node utils/build/dev.js && node utils/server.js -p 8080",
    "preview": "node utils/build/preview.js",
    "lint-core": "eslint src",
    "lint-addons": "eslint examples/jsm",
    "lint-examples": "eslint examples",
    "lint-editor": "eslint editor",
    "lint-manual": "eslint manual",
    "lint-test": "eslint test",
    "lint-utils": "eslint utils",
    "lint": "npm run lint-core",
    "lint-fix": "npm run lint-core -- --fix && npm run lint-addons -- --fix && npm run lint-examples -- --fix && npm run lint-editor -- --fix && npm run lint-manual -- --fix && npm run lint-test -- --fix && npm run lint-utils -- --fix",
    "test-unit": "qunit test/unit/three.source.unit.js",
    "test-unit-addons": "qunit test/unit/three.addons.unit.js",
    "test-e2e": "node test/e2e/puppeteer.js",
    "test-e2e-cov": "node test/e2e/check-coverage.js",
    "test-e2e-webgpu": "node test/e2e/puppeteer.js --webgpu",
    "test-treeshake": "rollup -c test/rollup.treeshake.config.js",
    "make-screenshot": "node test/e2e/puppeteer.js --make"
  },
  "keywords": [
    "three",
    "three.js",
    "javascript",
    "3d",
    "virtual-reality",
    "augmented-reality",
    "webgl",
    "webgl2",
    "webaudio",
    "webgpu",
    "webxr",
    "canvas",
    "svg",
    "html5"
  ],
  "author": "mrdoob",
  "license": "MIT",
  "bugs": {
    "url": "https://github.com/mrdoob/three.js/issues"
  },
  "homepage": "https://threejs.org/",
  "devDependencies": {
    "@eslint/js": "^9.0.0",
    "@rollup/plugin-node-resolve": "^16.0.0",
    "@rollup/plugin-terser": "^1.0.0",
    "eslint": "^9.0.0",
    "eslint-config-mdcs": "^5.0.0",
    "eslint-plugin-compat": "^7.0.0",
    "eslint-plugin-html": "^8.1.3",
    "eslint-plugin-jsdoc": "^62.0.0",
    "globals": "^17.0.0",
    "jpeg-js": "^0.4.4",
    "jsdoc": "^4.0.5",
    "magic-string": "^0.30.0",
    "pngjs": "^7.0.0",
    "puppeteer": "^24.40.0",
    "qunit": "^2.19.4",
    "rollup": "^4.6.0",
    "turndown": "^7.2.2"
  },
  "jspm": {
    "files": [
      "package.json",
      "LICENSE",
      "README.md",
      "build/three.js",
      "build/three.min.js",
      "build/three.module.js"
    ],
    "directories": {}
  }
}

```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `README.md`
```markdown
# three.js

[![NPM Package][npm]][npm-url]
[![Build Size][build-size]][build-size-url]
[![NPM Downloads][npm-downloads]][npmtrends-url]
[![jsDelivr Downloads][jsdelivr-downloads]][jsdelivr-url]
[![Discord][discord]][discord-url]

#### JavaScript 3D library

The aim of the project is to create an easy-to-use, lightweight, cross-browser, general-purpose 3D library. The current builds only include WebGL and WebGPU renderers but SVG and CSS3D renderers are also available as addons.

[Examples](https://threejs.org/examples/) &mdash;
[Docs](https://threejs.org/docs/) &mdash;
[Manual](https://threejs.org/manual/) &mdash;
[Wiki](https://github.com/mrdoob/three.js/wiki) &mdash;
[Migrating](https://github.com/mrdoob/three.js/wiki/Migration-Guide) &mdash;
[Questions](https://stackoverflow.com/questions/tagged/three.js) &mdash;
[Forum](https://discourse.threejs.org/) &mdash;
[Discord](https://discord.gg/56GBJwAnUS)

### Usage

This code creates a scene, a camera, and a geometric cube, and it adds the cube to the scene. It then creates a `WebGL` renderer for the scene and camera, and it adds that viewport to the `document.body` element. Finally, it animates the cube within the scene for the camera.

```javascript
import * as THREE from 'three';

const width = window.innerWidth, height = window.innerHeight;

// init

const camera = new THREE.PerspectiveCamera( 70, width / height, 0.01, 10 );
camera.position.z = 1;

const scene = new THREE.Scene();

const geometry = new THREE.BoxGeometry( 0.2, 0.2, 0.2 );
const material = new THREE.MeshNormalMaterial();

const mesh = new THREE.Mesh( geometry, material );
scene.add( mesh );

const renderer = new THREE.WebGLRenderer( { antialias: true } );
renderer.setSize( width, height );
renderer.setAnimationLoop( animate );
document.body.appendChild( renderer.domElement );

// animation

function animate( time ) {

	mesh.rotation.x = time / 2000;
	mesh.rotation.y = time / 1000;

	renderer.render( scene, camera );

}
```

If everything goes well, you should see [this](https://jsfiddle.net/w43x5Lgh/).

### Cloning this repository

Cloning the repo with all its history results in a ~2 GB download. If you don't need the whole history you can use the `depth` parameter to significantly reduce download size.

```sh
git clone --depth=1 https://github.com/mrdoob/three.js.git
```

### Change log

[Releases](https://github.com/mrdoob/three.js/releases)


[npm]: https://img.shields.io/npm/v/three
[npm-url]: https://www.npmjs.com/package/three
[build-size]: https://badgen.net/bundlephobia/minzip/three
[build-size-url]: https://bundlephobia.com/result?p=three
[npm-downloads]: https://img.shields.io/npm/dw/three
[npmtrends-url]: https://www.npmtrends.com/three
[jsdelivr-downloads]: https://data.jsdelivr.com/v1/package/npm/three/badge?style=rounded
[jsdelivr-url]: https://www.jsdelivr.com/package/npm/three
[discord]: https://img.shields.io/discord/685241246557667386
[discord-url]: https://discord.gg/56GBJwAnUS

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
