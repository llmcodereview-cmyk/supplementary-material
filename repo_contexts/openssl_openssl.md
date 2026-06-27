# Technical System Context: openssl/openssl

**Repository URL:** https://github.com/openssl/openssl
**Primary Language:** C
**Description:** General purpose TLS and crypto library

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .clang-format
- .codespellrc
- .ctags.d/
  - add-dir.ctags
  - exclude.ctags
  - langmap.ctags
  - openssl-stage1/
  - openssl-stage2/
- .git-blame-ignore-revs
- .gitattributes
- .github/
  - CODEOWNERS
  - FUNDING.yml
  - ISSUE_TEMPLATE.md
  - ISSUE_TEMPLATE/
  - PULL_REQUEST_TEMPLATE.md
  - dependabot.yml
  - workflows/
- .gitignore
- .gitmodules
- .pre-commit-config.yaml
- ACKNOWLEDGEMENTS.md
- AUTHORS.md
- CHANGES.md
- CODE-OF-CONDUCT.md
- CONTRIBUTING.md
- Configurations/
  - 00-base-templates.conf
  - 10-main.conf
  - 15-android.conf
  - 15-ios.conf
  - 50-cppbuilder.conf
  - 50-djgpp.conf
  - 50-haiku.conf
  - 50-masm.conf
  - 50-nonstop.conf
  - 50-os390.conf
  - 50-vms-x86_64.conf
  - 50-win-clang-cl.conf
  - 50-win-hybridcrt.conf
  - 50-win-onecore.conf
  - INTERNALS.Configure
  - README-design.md
  - README.md
  - common0.tmpl
  - descrip.mms.tmpl
  - gentemplate.pm
  - platform.pm
  - platform/
  - shared-info.pl
  - unix-Makefile.tmpl
  - unix-checker.pm
  - windows-checker.pm
  - windows-makefile.tmpl
- Configure
- HOWTO.md
- INSTALL.md
- LICENSE.txt
- NEWS.md
- NOTES-ANDROID.md
- NOTES-C99.md
- NOTES-DJGPP.md
- NOTES-NONSTOP.md
- NOTES-PERL.md
- NOTES-POSIX.md
- NOTES-UNIX.md
- NOTES-VALGRIND.md
- NOTES-VMS.md
- NOTES-WINDOWS.md
- README-FIPS.md
- README-PROVIDERS.md
- README-QUIC.md
- README.md
- SUPPORT.md
- VERSION.dat
- VMS/
  - VMSify-conf.pl
  - engine.opt
  - msg_install.com
  - msg_staging.com
  - openssl_ivp.com.in
  - openssl_shutdown.com.in
  - openssl_startup.com.in
  - openssl_utils.com.in
  - test-includes.com
  - translatesyms.pl
- apps/
  - CA.pl.in
  - asn1parse.c
  - build.info
  - ca-cert.srl
  - ca-key.pem
  - ca-req.pem
  - ca.c
  - cert.pem
  - ciphers.c
  - client.pem
  - cmp.c
  - cms.c
  - configutl.c
  - crl.c
  - crl2pkcs7.c
  - ct_log_list.cnf
  - demoSRP/
  - dgst.c
  - dhparam.c
  - dsa-ca.pem
  - dsa-pca.pem
  - dsa.c
  - dsa1024.pem
  - dsa512.pem
  - dsap.pem
  - dsaparam.c
  - ec.c
  - ech.c
  - ecparam.c
  - enc.c
  - errstr.c
  - fipsinstall.c
  - gendsa.c
  - genpkey.c
  - genrsa.c
  - include/
  - info.c
  - insta.ca.crt
  - kdf.c
  - lib/
  - list.c
  - mac.c
  - nseq.c
  - ocsp.c
  - openssl-vms.cnf
  - openssl.c
  - openssl.cnf
  - passwd.c
  - pca-cert.srl
  - pca-key.pem
  - pca-req.pem
  - pkcs12.c
  - pkcs7.c
  - pkcs8.c
  - pkey.c
  - pkeyparam.c
  - pkeyutl.c
  - prime.c
  - privkey.pem
  - progs.pl
  - rand.c
  - rehash.c
  - req.c
  - req.pem
  - rsa.c
  - rsa8192.pem
  - rsautl.c
  - s1024key.pem
  - s1024req.pem
  - s512-key.pem
  - s512-req.pem
  - s_client.c
  - s_server.c
  - s_time.c
  - server.pem
  - server.srl
  - server2.pem
  - sess_id.c
  - skeyutl.c
  - smime.c
  - speed.c
  - spkac.c
  - srp.c
  - storeutl.c
  - testCA.pem
  - testdsa.h
  - testrsa.h
  - timeouts.h
  - ts.c
  - tsget.in
  - verify.c
  - version.c
  - vms_decc_init.c
  - x509.c
- build.info
- cloudflare-quiche
- config
- config.com
- configdata.pm.in
- crypto/
  - LPdir_nyi.c
  - LPdir_unix.c
  - LPdir_vms.c
  - LPdir_win.c
  - LPdir_win32.c
  - LPdir_wince.c
  - README-sparse_array.md
  - aes/
  - aligned_alloc.c
  - alphacpuid.pl
  - aria/
  - arm64cpuid.pl
  - arm_arch.h
  - armcap.c
  - armv4cpuid.pl
  - array_alloc.c
  - asn1/
  - asn1_dsa.c
  - async/
  - bf/
  - bio/
  - bn/
  - bsearch.c
  - buffer/
  - build.info
  - c64xpluscpuid.pl
  - camellia/
  - cast/
  - chacha/
  - cmac/
  - cmp/
  - cms/
  - comp/
  - comp_methods.c
  - conf/
  - context.c
  - core_algorithm.c
  - core_fetch.c
  - core_namemap.c
  - cpt_err.c
  - cpuid.c
  - crmf/
  - cryptlib.c
  - ct/
  - ctype.c
  - cversion.c
  - defaults.c
  - der_writer.c
  - des/
  - deterministic_nonce.c
  - dh/
  - dllmain.c
  - dsa/
  - dso/
  - ebcdic.c
  - ec/
  - encode_decode/
  - err/
  - ess/
  - evp/
  - ex_data.c
  - ffc/
  - getenv.c
  - hashtable/
  - hmac/
  - hpke/
  - http/
  - ia64cpuid.S
  - idea/
  - indicator_core.c
  - info.c
  - init.c
  - initthread.c
  - kdf/
  - lhash/
  - lms/
  - loongarch64cpuid.pl
  - loongarch_arch.h
  - loongarchcap.c
  - md2/
  - md4/
  - md5/
  - mdc2/
  - mem.c
  - mem_clr.c
  - mem_sec.c
  - mips_arch.h
  - ml_dsa/
  - ml_kem/
  - modes/
  - o_dir.c
  - o_fopen.c
  - o_init.c
  - o_str.c
  - objects/
  - ocsp/
  - packet.c
  - param_build.c
  - param_build_set.c
  - params.c
  - params_dup.c
  - params_from_text.c
  - pariscid.pl
  - passphrase.c
  - pem/
  - perlasm/
  - pkcs12/
  - pkcs7/
  - poly1305/
  - ppccap.c
  - ppccpuid.pl
  - property/
  - provider.c
  - provider_child.c
  - provider_conf.c
  - provider_core.c
  - provider_local.h
  - provider_predefined.c
  - punycode.c
  - quic_vlint.c
  - rand/
  - rc2/
  - rc4/
  - rc5/
  - rcu_internal.h
  - ripemd/
  - riscv32cpuid.pl
  - riscv64cpuid.pl
  - riscvcap.c
  - rsa/
  - s390x_arch.h
  - s390xcap.c
  - s390xcpuid.pl
  - seed/
  - self_test_core.c
  - sha/
  - siphash/
  - sleep.c
  - slh_dsa/
  - sm2/
  - sm3/
  - sm4/
  - sparccpuid.S
  - sparcv9cap.c
  - sparse_array.c
  - srp/
  - ssl_err.c
  - sslerr.h
  - stack/
  - store/
  - thread/
  - threads_common.c
  - threads_lib.c
  - threads_none.c
  - threads_pthread.c
  - threads_win.c
  - time.c
  - trace.c
  - ts/
  - txt_db/
  - ui/
  - uid.c
  - vms_rms.h
  - whrlpool/
  - x509/
  - x86_64cpuid.pl
  - x86cpuid.pl
- demos/
  - Makefile
  - README.txt
  - bio/
  - build.info
  - certs/
  - cipher/
  - cms/
  - digest/
  - encode/
  - encrypt/
  - guide/
  - http3/
  - kdf/
  - keyexch/
  - mac/
  - pkcs12/
  - pkey/
  - quic/
  - signature/
  - smime/
  - sslecho/
- dev/
  - NEWS-FORMAT.md
  - README.md
  - release-aux/
  - release.sh
- doc/
  - HOWTO/
  - README.md
  - build.info
  - build.info.in
  - designs/
  - dir-locals.example.el
  - fingerprints.txt
  - images/
  - internal/
  - life-cycles/
  - man1/
  - man3/
  - man5/
  - man7/
  - openssl-c-indent.el
  - perlvars.pm
  - sbom.cdx.json
- exporters/
  - build.info
  - cmake/
  - pkg-config/
- external/
  - perl/
- funding.json
- fuzz/
  - README.md
  - acert.c
  - asn1.c
  - asn1parse.c
  - bignum.c
  - bndiv.c
  - build.info
  - client.c
  - cmp.c
  - cms.c
  - conf.c
  - corpora
  - crl.c
  - ct.c
  - decoder.c
  - driver.c
  - dtlsclient.c
  - dtlsserver.c
  - fuzz_introspector_exclusion.config
  - fuzz_rand.c
  - fuzzer.h
  - hashtable.c
  - helper.py
  - mkfuzzoids.pl
  - ml-dsa.c
  - ml-kem.c
  - oids.txt
  - pem.c
  - pkcs12.c
  - provider.c
  - punycode.c
  - quic-client.c
  - quic-lcidm.c
  - quic-rcidm.c
  - quic-server.c
  - quic-srtm.c
  - server.c
  - slh-dsa.c
  - smime.c
  - test-corpus.c
  - v3name.c
  - x509.c
- gost-engine
- include/
  - crypto/
  - internal/
  - openssl/
- krb5
- ms/
  - applink.c
  - cmp.pl
  - uplink-common.pl
  - uplink-ia64.pl
  - uplink-x86.pl
  - uplink-x86_64.pl
  - uplink.c
  - uplink.h
- oqs-provider
- os-dep/
  - Apple/
  - haiku.h
- pkcs11-provider
- providers/
  - baseprov.c
  - build.info
  - common/
  - decoders.inc
  - defltprov.c
  - encoders.inc
  - fips-sources.checksums
  - fips.checksum
  - fips.module.sources
  - fips/
  - implementations/
  - legacyprov.c
  - nullprov.c
  - prov_running.c
  - stores.inc
- pyca-cryptography
- python-ecdsa
- ssl/
  - bio_ssl.c
  - build.info
  - d1_lib.c
  - d1_msg.c
  - d1_srtp.c
  - ech/
  - methods.c
  - pqueue.c
  - priority_queue.c
  - quic/
  - record/
  - rio/
  - s3_enc.c
  - s3_lib.c
  - s3_msg.c
  - ssl_asn1.c
  - ssl_cert.c
  - ssl_cert_comp.c
  - ssl_cert_table.h
  - ssl_ciph.c
  - ssl_conf.c
  - ssl_err_legacy.c
  - ssl_init.c
  - ssl_lib.c
  - ssl_local.h
  - ssl_mcnf.c
  - ssl_rsa.c
  - ssl_rsa_legacy.c
  - ssl_sess.c
  - ssl_stat.c
  - ssl_txt.c
  - ssl_utst.c
  - statem/
  - t1_enc.c
  - t1_lib.c
  - t1_trce.c
  - tls13_enc.c
  - tls_depr.c
  - tls_srp.c
- test/
  - CAtsa.cnf
  - README-dev.md
  - README-external.md
  - README.md
  - README.ssltest.md
  - aborttest.c
  - acvp_test.c
  - acvp_test.inc
  - aesgcmtest.c
  - aeswrap_test.c
  - algorithmid_test.c
  - asn1_decode_test.c
  - asn1_dsa_internal_test.c
  - asn1_encode_test.c
  - asn1_internal_test.c
  - asn1_stable_parse_test.c
  - asn1_string_table_test.c
  - asn1_string_test.c
  - asn1_time_test.c
  - asynciotest.c
  - asynctest.c
  - bad_dtls_test.c
  - base64_simdutf_test.c
  - bftest.c
  - bio_addr_test.c
  - bio_base64_test.c
  - bio_callback_test.c
  - bio_comp_test.c
  - bio_core_test.c
  - bio_dgram_test.c
  - bio_enc_test.c
  - bio_eof_test.c
  - bio_memleak_test.c
  - bio_meth_test.c
  - bio_prefix_text.c
  - bio_pw_callback_test.c
  - bio_readbuffer_test.c
  - bio_socket_sigpipe_test.c
  - bio_tfo_test.c
  - bn_internal_test.c
  - bn_rand_range.h
  - bntest.c
  - bntests.pl
  - build.info
  - build_wincrypt_test.c
  - byteorder_test.c
  - ca-and-certs.cnf
  - ca_internals_test.c
  - casttest.c
  - cc_dummy.c
  - cert_comp_test.c
  - certs/
  - chacha_internal_test.c
  - cipher_overhead_test.c
  - cipherbytes_test.c
  - cipherlist_test.c
  - ciphername_test.c
  - clienthellotest.c
  - cmactest.c
  - cmp_asn_test.c
  - cmp_client_test.c
  - cmp_ctx_test.c
  - cmp_hdr_test.c
  - cmp_msg_test.c
  - cmp_protect_test.c
  - cmp_server_test.c
  - cmp_status_test.c
  - cmp_vfy_test.c
  - cms-examples.pl
  - cms-msg/
  - cmsapitest.c
  - conf_include_test.c
  - confdump.c
  - constant_time_test.c
  - context_internal_test.c
  - crltest.c
  - ct/
  - ct_test.c
  - ctype_internal_test.c
  - curve448_internal_test.c
  - d2i-tests/
  - d2i_test.c
  - dane-cross.in
  - danetest.c
  - danetest.in
  - danetest.pem
  - data.bin
  - data2.bin
  - decap_out.bin
  - decoder_propq_test.c
  - default-and-fips.cnf
  - default-and-jitter.cnf
  - default-and-legacy.cnf
  - default-for-evptest.cnf
  - default-recordpadding.cnf
  - default.cnf
  - defltfips_test.c
  - destest.c
  - dhkem_test.inc
  - dhtest.c
  - drbgtest.c
  - dsa_no_digest_size_test.c
  - dsatest.c
  - dtls_ccs_reorder_test.c
  - dtls_mtu_test.c
  - dtlstest.c
  - dtlsv1listentest.c
  - ec_internal_test.c
  - ecdsatest.c
  - ecdsatest.h
  - ech_corrupt_test.c
  - ech_test.c
  - ecstresstest.c
  - ectest.c
  - encap_out.bin
  - encap_secret.bin
  - endecode_test.c
  - endecoder_legacy_test.c
  - engine_stubs_test.c
  - errtest.c
  - evp_byname_test.c
  - evp_extra_test.c
  - evp_extra_test2.c
  - evp_fetch_prov_test.c
  - evp_kdf_test.c
  - evp_libctx_test.c
  - evp_pkey_ctx_new_from_name.c
  - evp_pkey_dhkem_test.c
  - evp_pkey_dparams_test.c
  - evp_pkey_provided_test.c
  - evp_skey_test.c
  - evp_test.c
  - evp_xof_test.c
  - exdatatest.c
  - exptest.c
  - ext_internal_test.c
  - fake_cipherprov.c
  - fake_cipherprov.h
  - fake_pipelineprov.c
  - fake_pipelineprov.h
  - fake_rsaprov.c
  - fake_rsaprov.h
  - fatalerrtest.c
  - ffc_internal_test.c
  - filterprov.c
  - filterprov.h
  - fips-alt.cnf
  - fips-and-base.cnf
  - fips.cnf
  - fips_version_test.c
  - generate_buildtest.pl
  - generate_ssl_tests.pl
  - gmdifftest.c
  - handshake-memfail.c
  - helpers/
  - hexstr_test.c
  - hmactest.c
  - hpke_test.c
  - http_test.c
  - ideatest.c
  - igetest.c
  - insta.priv.pem
  - insta_ca.cert.pem
  - invalid-x509.cnf
  - json_test.c
  - keymgmt_internal_test.c
  - legacy.cnf
  - lhash_test.c
  - libctx_config_test.c
  - list_test.c
  - lms.inc
  - lms_common.inc
  - lms_parse.py
  - lms_test.c
  - load_key_certs_crls_memfail.c
  - localetest.c
  - mdc2_internal_test.c
  - mdc2test.c
  - mem_alloc_custom_fns_test.c
  - mem_alloc_test.c
  - membio_test.c
  - memleaktest.c
  - ml_dsa.inc
  - ml_dsa_internal_test.c
  - ml_dsa_test.c
  - ml_kem_evp_extra_test.c
  - ml_kem_internal_test.c
  - mldsa_parse.py
  - mldsa_wycheproof_parse.py
  - mlkem_parse.py
  - modes_internal_test.c
  - moduleloadtest.c
  - namemap_internal_test.c
  - nocache-and-default.cnf
  - nodefltctxtest.c
  - null.cnf
  - ocsp-tests/
  - ocspapitest.c
  - ossl_store_test.c
  - p_minimal.c
  - p_ossltest.c
  - p_test.c
  - packettest.c
  - pairwise_fail_test.c
  - param_build_test.c
  - params_api_test.c
  - params_conversion_test.c
  - params_test.c
  - pathed.cnf
  - pbelutest.c
  - pbetest.c
  - pem_read_depr_test.c
  - pemtest.c
  - pkcs12_api_test.c
  - pkcs12_format_test.c
  - pkcs7-1.pem
  - pkcs7.pem
  - pkcs7_test.c
  - pkey_meth_kdf_test.c
  - pkits-test.pl
  - poly1305_internal_test.c
  - priority_queue_test.c
  - property_memfail.c
  - property_test.c
  - prov_config_test.c
  - provfetchtest.c
  - provider_default_search_path_test.c
  - provider_fallback_test.c
  - provider_internal_test.c
  - provider_internal_test.cnf.in
  - provider_pkey_test.c
  - provider_status_test.c
  - provider_test.c
  - proxy.cnf
  - punycode_test.c
  - quic-openssl-docker/
  - quic_ackm_test.c
  - quic_cc_test.c
  - quic_cfq_test.c
  - quic_client_test.c
  - quic_fc_test.c
  - quic_fifd_test.c
  - quic_lcidm_test.c
  - quic_multistream_test.c
  - quic_newcid_test.c
  - quic_qlog_test.c
  - quic_rcidm_test.c
  - quic_record_test.c
  - quic_record_test_util.h
  - quic_srt_gen_test.c
  - quic_srtm_test.c
  - quic_stream_test.c
  - quic_tserver_test.c
  - quic_txp_test.c
  - quic_txpim_test.c
  - quic_wire_test.c
  - quicapitest.c
  - quicfaultstest.c
  - radix/
  - rand_status_test.c
  - rand_test.c
  - rc2test.c
  - rc4test.c
  - rc5test.c
  - rdcpu_sanitytest.c
  - recipes/
  - recordlentest.c
  - recursive.cnf
  - rpktest.c
  - rsa_complex.c
  - rsa_mp_test.c
  - rsa_sp800_56b_test.c
  - rsa_test.c
  - rsa_x931_test.c
  - run_tests.pl
  - safe_math_test.c
  - sanitytest.c
  - secmemtest.c
  - serverinfo.pem
  - serverinfo2.pem
  - servername_test.c
  - sha_test.c
  - shibboleth.pfx
  - shlibloadtest.c
  - simpledynamic.c
  - simpledynamic.h
  - siphash_internal_test.c
  - slh_dsa.inc
  - slh_dsa_test.c
  - slhdsa_parse.py
  - sm2_internal_test.c
  - sm3_internal_test.c
  - sm4_internal_test.c
  - smcont.bin
  - smcont.txt
  - smcont_zero.txt
  - smime-certs/
  - smime-eml/
  - sparse_array_test.c
  - srptest.c
  - ssl-tests/
  - ssl_cert_table_internal_test.c
  - ssl_ctx_test.c
  - ssl_handshake_rtt_test.c
  - ssl_old_test.c
  - ssl_test.c
  - ssl_test.tmpl
  - ssl_test_ctx_test.c
  - ssl_test_ctx_test.cnf
  - sslapitest.c
  - sslbuffertest.c
  - sslcorrupttest.c
  - stack_test.c
  - strtoultest.c
  - sysdefaulttest.c
  - test.cnf
  - test_asn1_genconf.cnf
  - test_asn1_parse.cnf
  - test_test.c
  - testcrl.pem
  - testdsa.pem
  - testdsapub.pem
  - testec-p112r1.pem
  - testec-p256.pem
  - testec-sm2.pem
  - testecpub-p256.pem
  - tested25519.pem
  - tested25519pub.pem
  - tested448.pem
  - tested448pub.pem
  - testmldsa44.pem
  - testmldsa44pub.pem
  - testmldsa65.pem
  - testmldsa65pub.pem
  - testmldsa87.pem
  - testmldsa87pub.pem
  - testp7.pem
  - testreq2.pem
  - testrsa.pem
  - testrsa2048.pem
  - testrsa2048pub.pem
  - testrsa_withattrs.der
  - testrsa_withattrs.pem
  - testrsapss.pem
  - testrsapssmandatory.pem
  - testrsapub.pem
  - testsid.pem
  - testutil.h
  - testutil/
  - testx509.pem
  - threadpool_test.c
  - threadstest.c
  - threadstest.h
  - threadstest_fips.c
  - time_offset_test.c
  - time_test.c
  - timing_load_creds.c
  - tls-max-v11.cnf
  - tls-max-v12.cnf
  - tls-provider.c
  - tls13ccstest.c
  - tls13encryptiontest.c
  - tls13groupselection_test.c
  - tls13secretstest.c
  - tls13tickettest.c
  - trace_api_test.c
  - uitest.c
  - upcallstest.c
  - user_property_test.c
  - v3-cert1.pem
  - v3-cert2.pem
  - v3_ca_exts.cnf
  - v3ext.c
  - v3nametest.c
  - verify_extra_test.c
  - versions.c
  - wpackettest.c
  - x509_acert_test.c
  - x509_check_cert_pkey_test.c
  - x509_dup_cert_test.c
  - x509_internal_test.c
  - x509_load_cert_file_test.c
  - x509_memfail.c
  - x509_req_test.c
  - x509_test.c
  - x509_time_test.c
  - x509aux.c
- tlsfuzzer
- tlslite-ng
- util/
  - add-depends.pl
  - analyze-contention-log.sh
  - build.info
  - c-compress-test.pl
  - cavs-to-evptest.pl
  - check-malloc-errs
  - check-news-changes.sh
  - checkplatformsyms.pl
  - ck_errf.pl
  - copy.pl
  - ctags.sh
  - dofile.pl
  - echo.pl
  - err-to-raise
  - find-doc-nits
  - find-unused-errs
  - fips-checksums.sh
  - fix-deprecation
  - fix-includes
  - fix-includes.sed
  - help.pl
  - indent.pro
  - lang-compress.pl
  - libcrypto.num
  - libssl.num
  - lock-contention-graph.sh
  - markdownlint.rb
  - merge-err-lines
  - missingcrypto-internal.txt
  - missingcrypto.txt
  - missingmacro.txt
  - missingssl-internal.txt
  - missingssl.txt
  - mk-fipsmodule-cnf.pl
  - mkbuildinf.pl
  - mkdef.pl
  - mkdir-p.pl
  - mkerr.pl
  - mkinstallvars.pl
  - mknum.pl
  - mkpod2html.pl
  - mkrc.pl
  - mktar.sh
  - opensslwrap.sh
  - other-internal.syms
  - other.syms
  - perl/
  - platform_symbols/
  - providers.num
  - reformat-patches.sh
  - shlib_wrap.sh.in
  - su-filter.pl
  - update_abi_check.sh
  - valgrind.suppression
  - withlibctx.pl
  - wrap.pl.in
  - write-man-symlinks
- wycheproof
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*

No standard dependency manifest found.

---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `CONTRIBUTING.md`
```markdown
HOW TO CONTRIBUTE TO OpenSSL
============================

Please visit our [Getting Started] page for other ideas about how to contribute.

  [Getting Started]: <https://openssl-library.org/community/getting-started>

Development is done on GitHub in the [openssl/openssl] repository.

  [openssl/openssl]: <https://github.com/openssl/openssl>

To request a new feature, ask a question, or report a bug,
please open an [issue on GitHub](https://github.com/openssl/openssl/issues).

To submit a patch or implement a new feature, please open a
[pull request on GitHub](https://github.com/openssl/openssl/pulls).
If you are thinking of making a large contribution,
open an issue for it before starting work, to get comments from the community.
Someone may be already working on the same thing,
or there may be special reasons why a feature is not implemented.

Similarly, if you plan to submit many pull requests, please start with
a representative sample (no more than 3 or 4) and open an issue
explaining your process. The OpenSSL project has limited resources,
especially when it comes to reviewers, so we appreciate advanced
communication before submitting many pull requests. In addition,
contributors should personally evaluate potential patches generated by
automated tools.

Provide a clear description of the issue or feature being addressed,
including any relevant implementation details and, for performance
improvements, benchmark results.

Pull requests and commits should be self-contained, enabling readers to
understand what changed and why without needing to reference related
issues or having prior knowledge.  Commit messages should include all
relevant details to help future contributors follow the git history,
with clear explanations of what is changing and why.  Long descriptions
are encouraged if they aid understanding.  Commit message titles (their
first line) should be kept to 50-70 characters if possible.

Pull Requests (PR's) go through multiple phases before they are merged. In the
first phase the label 'approval: review pending' is added. Once you receive 2 or
more approvals from [Committers] the label is changed to 'approval: done' and
24 hours after this the label changes to 'approval: ready to merge'. At some time
after this your PR will be merged and the PR is closed. Reviewers may ask you to
make changes at any phase before the Pull Request is merged, and any changes
(that are not just a rebase) will require re-approval.

[Committers]: https://openssl-library.org/about/committers/index.html

To make it easier to review and accept your pull request, please follow these
guidelines:

 1. Anything other than a trivial contribution requires a [Contributor
    License Agreement] (CLA), giving us permission to use your code.
    If your contribution is too small to require a CLA (e.g., fixing a spelling
    mistake), then place the text "`CLA: trivial`" on a line by itself below
    the rest of your commit message separated by an empty line, like this:

    ```
        One-line summary of trivial change

        Optional main body of commit message. It might contain a sentence
        or two explaining the trivial change.

        CLA: trivial
    ```

    It is not sufficient to only place the text "`CLA: trivial`" in the GitHub
    pull request description.

    [Contributor License Agreement]: <https://www.openssl.org/policies/cla.html>

    To amend a missing "`CLA: trivial`" line after submission, do the following:

    ```
        git commit --amend
        # add the line, save and quit the editor
        git push -f [<repository> [<branch>]]
    ```

 2. All source files should start with the following text (with
    appropriate comment characters at the start of each line and the
    year(s) updated):

    ```
        Copyright 20xx-20yy The OpenSSL Project Authors. All Rights Reserved.

        Licensed under the Apache License 2.0 (the "License").  You may not use
        this file except in compliance with the License.  You can obtain a copy
        in the file LICENSE in the source distribution or at
        https://www.openssl.org/source/license.html
    ```

 3. Patches should be as current as possible; expect to have to rebase
    often. We do not accept merge commits, you will have to remove them
    (usually by rebasing) before it will be acceptable.

 4. Code provided should follow our [coding style] and [documentation policy]
    and compile without warnings.
    Consistent formatting is enforced by using `clang-format` with configuration
    stored in [.clang-format](.clang-format). OpenSSL uses `WebKit` style.
    You can configure git pre-commit to automatically reformat your code with
    [.pre-commit-config.yaml](.pre-commit-config.yaml) configuration.
    There is also a [Perl tool](util/reformat-patches.sh) to help with
    reformatting existing patches.

    Where `gcc` or `clang` is available, you should use the
    `--strict-warnings` `Configure` option.  OpenSSL compiles on many varied
    platforms: try to ensure you only use portable features.
    Clean builds via GitHub Actions are required. They are started automatically
    whenever a PR is created or updated by committers.

    [coding style]: https://openssl-library.org/policies/technical/coding-style/
    [documentation policy]: https://openssl-library.org/policies/technical/documentation-policy/

 5. When at all possible, code contributions should include tests. These can
    either be added to an existing test, or completely new.  Please see
    [test/README.md](test/README.md) for information on the test framework.

 6. New features or changed functionality must include
    documentation. Please look at the `.pod` files in `doc/man[1357]` for
    examples of our style. Run `make doc-nits` to make sure that your
    documentation changes are clean.

 7. For user visible changes (API changes, behaviour changes, ...),
    consider adding a note in [CHANGES.md](CHANGES.md).
    This could be a summarising description of the change, and could
    explain the grander details.
    Have a look through existing entries for inspiration.
    Please note that this is NOT simply a copy of git-log one-liners.
    Also note that security fixes get an entry in [CHANGES.md](CHANGES.md).
    This file helps users get more in-depth information of what comes
    with a specific release without having to sift through the higher
    noise ratio in git-log.

 8. Guidelines on how to integrate error output of new crypto library modules
    can be found in [crypto/err/README.md](crypto/err/README.md).

 9. Once your Pull Request gets to the stage of being reviewed fixup commits
    should be used where possible. Fixup commits are squashed when the PR is
    finally merged. Fixup commits are done in the following way:

    ```

        # Add one or more updated files that needed changes
        git add <filename>

        # Do a fixup commit
        # <commit-id> is the id of a previous commit that you want to fix up.
        git commit --fixup <commit-id>

        # Do a non forced push
        git push
    ```

    To view commit-id's use:

    ```
       git log
    ```

10. If a Pull Request addresses an [issue](https://github.com/openssl/openssl/issues/)
    the commit should include the line:

    ```
        Fixes #XXXXX
    ```

    where XXXXX is the issue number.

```

### Source: `README.md`
```markdown
Welcome to the OpenSSL Project
==============================

[![openssl logo]][www.openssl.org]

[![github actions ci badge]][github actions ci]
[![Nightly OS Zoo ci badge](https://github.com/openssl/openssl/actions/workflows/os-zoo.yml/badge.svg)](https://github.com/openssl/openssl/actions/workflows/os-zoo.yml)
[![Provider Compatibility](https://github.com/openssl/openssl/actions/workflows/provider-compatibility.yml/badge.svg)](https://github.com/openssl/openssl/actions/workflows/provider-compatibility.yml)
[![Quic Interop](https://github.com/openssl/openssl/actions/workflows/run_quic_interop.yml/badge.svg)](https://github.com/openssl/openssl/actions/workflows/run_quic_interop.yml)
[![Daily checks](https://github.com/openssl/openssl/actions/workflows/run-checker-daily.yml/badge.svg)](https://github.com/openssl/openssl/actions/workflows/run-checker-daily.yml)
[![LFX Health Score](https://insights.linuxfoundation.org/api/badge/health-score?project=openssl)](https://insights.linuxfoundation.org/project/openssl)

OpenSSL is a robust, commercial-grade, full-featured Open Source Toolkit
for the Transport Layer Security (TLS, formerly SSL), Datagram TLS (DTLS), and QUIC protocols.

The protocol implementations are based on a full-strength general purpose
cryptographic library, which can also be used stand-alone. Also included is a
cryptographic module validated to conform with FIPS standards.

OpenSSL is descended from the SSLeay library developed by Eric A. Young
and Tim J. Hudson.

The official Home Page of the OpenSSL Project is [www.openssl.org].

Table of Contents
=================

 - [Overview](#overview)
 - [Download](#download)
 - [Build and Install](#build-and-install)
 - [Documentation](#documentation)
 - [License](#license)
 - [Support](#support)
 - [Contributing](#contributing)
 - [Legalities](#legalities)

Overview
========

The OpenSSL toolkit includes:

- **libssl**
  an implementation of all TLS protocol versions up to TLSv1.3 ([RFC 8446]),
  DTLS protocol versions up to DTLSv1.2 ([RFC 6347]) and
  the QUIC version 1 protocol ([RFC 9000]).

- **libcrypto**
  a full-strength general purpose cryptographic library. It constitutes the
  basis of the TLS implementation, but can also be used independently.

- **openssl**
  the OpenSSL command line tool, a swiss army knife for cryptographic tasks,
  testing and analyzing. It can be used for
  - creation of key parameters
  - creation of X.509 certificates, CSRs and CRLs
  - calculation of message digests
  - encryption and decryption
  - SSL/TLS/DTLS and client and server tests
  - QUIC client tests
  - handling of S/MIME signed or encrypted mail
  - and more...

Download
========

For Production Use
------------------

Source code tarballs of the official releases can be downloaded from
[openssl-library.org/source/](https://openssl-library.org/source/).
The OpenSSL project does not distribute the toolkit in binary form.

However, for a large variety of operating systems precompiled versions
of the OpenSSL toolkit are available. In particular, on Linux and other
Unix operating systems, it is normally recommended to link against the
precompiled shared libraries provided by the distributor or vendor.

We also maintain a list of third parties that produce OpenSSL binaries for
various Operating Systems (including Windows) on the [Binaries] page on our
wiki.

For Testing and Development
---------------------------

Although testing and development could in theory also be done using
the source tarballs, having a local copy of the git repository with
the entire project history gives you much more insight into the
code base.

The main OpenSSL Git repository is private.
There is a public GitHub mirror of it at [github.com/openssl/openssl],
which is updated automatically from the former on every commit.

A local copy of the Git repository can be obtained by cloning it from
the GitHub mirror using

    git clone https://github.com/openssl/openssl.git

If you intend to contribute to OpenSSL, either to fix bugs or contribute
new features, you need to fork the GitHub mirror and clone your public fork
instead.

    git clone https://github.com/yourname/openssl.git

This is necessary because all development of OpenSSL nowadays is done via
GitHub pull requests. For more details, see [Contributing](#contributing).

Build and Install
=================

After obtaining the Source, have a look at the [INSTALL](INSTALL.md) file for
detailed instructions about building and installing OpenSSL. For some
platforms, the installation instructions are amended by a platform specific
document.

 * [Notes for UNIX-like platforms](NOTES-UNIX.md)
 * [Notes for Android platforms](NOTES-ANDROID.md)
 * [Notes for Windows platforms](NOTES-WINDOWS.md)
 * [Notes for the DOS platform with DJGPP](NOTES-DJGPP.md)
 * [Notes for the OpenVMS platform](NOTES-VMS.md)
 * [Notes on Perl](NOTES-PERL.md)
 * [Notes on Valgrind](NOTES-VALGRIND.md)

Specific notes on upgrading to OpenSSL 3.x from previous versions can be found
in the [ossl-guide-migration(7ossl)] manual page.

Documentation
=============

README Files
------------

There are some README.md files in the top level of the source distribution
containing additional information on specific topics.

 * [Information about the OpenSSL QUIC protocol implementation](README-QUIC.md)
 * [Information about the OpenSSL Provider architecture](README-PROVIDERS.md)
 * [Information about using the OpenSSL FIPS validated module](README-FIPS.md)

The OpenSSL Guide
-----------------

There are some tutorial and introductory pages on some important OpenSSL topics
within the [OpenSSL Guide].

Manual Pages
------------

The manual pages for the master branch and all current stable releases are
available online.

- [OpenSSL master](https://docs.openssl.org/master/)
- [OpenSSL 3.6](https://docs.openssl.org/3.6/)
- [OpenSSL 3.5](https://docs.openssl.org/3.5/)
- [OpenSSL 3.4](https://docs.openssl.org/3.4/)
- [OpenSSL 3.3](https://docs.openssl.org/3.3/)
- [OpenSSL 3.2](https://docs.openssl.org/3.2/)
- [OpenSSL 3.0](https://docs.openssl.org/3.0/)

Demos
-----

There are numerous source code demos for using various OpenSSL capabilities in the
[demos subfolder](./demos).

Wiki
----

There is a [GitHub Wiki] which is currently not very active.

License
=======

OpenSSL is licensed under the Apache License 2.0, which means that
you are free to get and use it for commercial and non-commercial
purposes as long as you fulfill its conditions.

See the [LICENSE.txt](LICENSE.txt) file for more details.

Support
=======

There are various ways to get in touch. The correct channel depends on
your requirement. See the [SUPPORT](SUPPORT.md) file for more details.

Contributing
============

If you are interested and willing to contribute to the OpenSSL project,
please take a look at the [CONTRIBUTING](CONTRIBUTING.md) file.

Legalities
==========

A number of nations restrict the use or export of cryptography. If you are
potentially subject to such restrictions, you should seek legal advice before
attempting to develop or distribute cryptographic code.

Copyright
=========

Copyright (c) 1998-2026 The OpenSSL Project Authors

Copyright (c) 1995-1998 Eric A. Young, Tim J. Hudson

All rights reserved.

<!-- Links  -->

[www.openssl.org]:
    <https://www.openssl.org>
    "OpenSSL Homepage"

[github.com/openssl/openssl]:
    <https://github.com/openssl/openssl>
    "OpenSSL GitHub Mirror"

[GitHub Wiki]:
    <https://github.com/openssl/openssl/wiki>
    "OpenSSL Wiki"

[ossl-guide-migration(7ossl)]:
    <https://docs.openssl.org/master/man7/ossl-guide-migration>
    "OpenSSL Migration Guide"

[RFC 8446]:
     <https://tools.ietf.org/html/rfc8446>

[RFC 6347]:
     <https://tools.ietf.org/html/rfc6347>

[RFC 9000]:
     <https://tools.ietf.org/html/rfc9000>

[Binaries]:
    <https://github.com/openssl/openssl/wiki/Binaries>
    "List of third party OpenSSL binaries"

[OpenSSL Guide]:
    <https://docs.openssl.org/master/man7/ossl-guide-introduction>
    "An introduction to OpenSSL"

<!-- Logos and Badges -->

[openssl logo]:
    doc/images/openssl.svg
    "OpenSSL Logo"

[github actions ci badge]:
    <https://github.com/openssl/openssl/workflows/GitHub%20CI/badge.svg>
    "GitHub Actions CI Status"

[github actions ci]:
    <https://github.com/openssl/openssl/actions/workflows/ci.yml>
    "GitHub Actions CI"

[appveyor badge]:
    <https://ci.appveyor.com/api/projects/status/8e10o7xfrg73v98f/branch/master?svg=true>
    "AppVeyor Build Status"

[appveyor jobs]:
    <https://ci.appveyor.com/project/openssl/openssl/branch/master>
    "AppVeyor Jobs"

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
