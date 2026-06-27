# Technical System Context: bumptech/glide

**Repository URL:** https://github.com/bumptech/glide
**Primary Language:** Java
**Description:** An image loading and caching library for Android focused on smooth scrolling

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .github/
  - stale.yml
  - workflows/
- .gitignore
- .gitmodules
- .idea/
  - codeStyleSettings.xml
  - inspectionProfiles/
- CONTRIBUTING.md
- ISSUE_TEMPLATE.md
- LICENSE
- PULL_REQUEST_TEMPLATE.md
- README.md
- annotation/
  - .gitignore
  - build.gradle.kts
  - compiler/
  - gradle.properties
  - ksp/
  - src/
- benchmark/
  - benchmark-proguard-rules.pro
  - build.gradle.kts
  - gradle.properties
  - src/
- build.gradle
- checkstyle.xml
- checkstyle_suppressions.xml
- debug.keystore
- exifsamples/
  - Landscape_0.jpg
  - Landscape_1.jpg
  - Landscape_2.jpg
  - Landscape_3.jpg
  - Landscape_4.jpg
  - Landscape_5.jpg
  - Landscape_6.jpg
  - Landscape_7.jpg
  - Landscape_8.jpg
  - Portrait_0.jpg
  - Portrait_1.jpg
  - Portrait_2.jpg
  - Portrait_3.jpg
  - Portrait_4.jpg
  - Portrait_5.jpg
  - Portrait_6.jpg
  - Portrait_7.jpg
  - Portrait_8.jpg
- gcloud-bumptech.json.enc
- gcloud-sjudd.json.enc
- glide/
  - build.gradle
  - gradle.properties
- gradle.properties
- gradle/
  - libs.versions.toml
  - wrapper/
- gradlew
- gradlew.bat
- instrumentation/
  - build.gradle.kts
  - gradle.properties
  - src/
- integration/
  - avif/
  - build.gradle.kts
  - compose/
  - concurrent/
  - cronet/
  - gifencoder/
  - gradle.properties
  - ktx/
  - okhttp/
  - okhttp3/
  - okhttp4/
  - recyclerview/
  - sqljournaldiskcache/
  - volley/
- library/
  - build.gradle
  - gradle.properties
  - lint.xml
  - pmd-ruleset.xml
  - pmd/
  - proguard-rules.txt
  - src/
  - test/
- mocks/
  - build.gradle.kts
  - gradle.properties
  - lint.xml
  - src/
- renovate.json
- samples/
  - contacturi/
  - flickr/
  - gallery/
  - giphy/
  - imgur/
  - svg/
- scripts/
  - run_instrumentation_tests.sh
  - update_javadocs.sh
  - upload.gradle.kts
- settings.gradle.kts
- static/
  - glide_circle_logo.png
  - glide_logo.png
  - logo-icon.svg
  - logo-styles.css
- testutil/
  - build.gradle.kts
  - src/
- third_party/
  - disklrucache/
  - gif_decoder/
  - gif_encoder/
  - gradle.properties
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `build.gradle`
```gradle
import org.gradle.api.tasks.testing.logging.TestExceptionFormat
import se.bjurr.violations.gradle.plugin.ViolationsTask

buildscript {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }

    dependencies {
        classpath libs.android.gradle
        if (!hasProperty('DISABLE_ERROR_PRONE')) {
            classpath libs.errorprone.gradle
        }
        classpath libs.proguard.gradle
        classpath libs.violations
        classpath libs.androidx.benchmark.gradle
        classpath libs.kotlin.gradle
        classpath libs.ksp.gradle.plugin
        classpath libs.coroutines.binarycompat.gradle
        classpath libs.dokka.gradle
        classpath libs.vanniktech
        classpath 'com.guardsquare:proguard-gradle:' + (JavaVersion.current().isCompatibleWith(JavaVersion.VERSION_11) ? '7.3.2' : '7.1.0')
    }
}

plugins {
    alias libs.plugins.ktfmt
}

apply plugin: 'binary-compatibility-validator'
apply plugin: 'org.jetbrains.dokka'

apiValidation {
    ignoredProjects += ["ksp", "test", "gallery", "integrationtest", "sqljournaldiskcache"]
    nonPublicMarkers += ["com.bumptech.glide.integration.ktx.InternalGlideApi"]
}

// See http://blog.joda.org/2014/02/turning-off-doclint-in-jdk-8-javadoc.html.
if (JavaVersion.current().isJava8Compatible()) {
    allprojects {
        tasks.withType(Javadoc) {
            options.addStringOption('Xdoclint:none', '-quiet')
        }
    }
}

dokkaHtmlMultiModule.configure {
    moduleName.set("Glide")
}
afterEvaluate {
    tasks.named("dokkaHtmlMultiModule") {
        pluginsMapConfiguration.set(
                [
        "org.jetbrains.dokka.base.DokkaBase": """{
          "customStyleSheets": ["${projectDir.toString()}/static/logo-styles.css"],
          "customAssets" : ["${projectDir.toString()}/static/logo-icon.svg", "${projectDir.toString()}/static/glide_circle_logo.png"]
         }"""
                ]
        )
    }
}

subprojects { project ->

    // Exclude packages not intended for public use.
    if ([
          "testutil",
          "flickr",
          "giphy",
          "imgur",
          "svg",
          "gallery",
          "contacturi",
          "test",
          "gif_decoder",
          "gifencoder",
          "compiler",
          "benchmark",
          "integrationtest",
          "instrumentation",
          "glide-parent",
          "integration",
          "samples",
          "third_party"
    ].contains(project.getName())) {
        afterEvaluate {
            project.apply plugin: 'org.jetbrains.dokka'

            project.tasks.dokkaHtmlPartial.enabled = false
        }
    } else {
        apply plugin: "com.ncorti.ktfmt.gradle"
        ktfmt {
            kotlinLangStyle()
        }

        afterEvaluate {
            project.apply plugin: 'org.jetbrains.dokka'

            project.tasks.dokkaHtmlPartial.configure {
                dokkaSourceSets {
                    // Kotlin works out of the box
                     if (!project.plugins.hasPlugin("kotlin-android") && project.plugins.hasPlugin("com.android.library")) {
                        // Java Android modules
                        register("main") {
                            sourceRoots.from(project.android.sourceSets.main.java.srcDirs)

                        }
                    } else if (project.plugins.hasPlugin("java") && "ksp" != project.getName()) {
                        // Java only modules (ksp is not useful and uses multiple plugins)
                        register("main") {
                            sourceRoots.from(sourceSets.main.java.srcDirs)
                        }
                    }
                }
            }
        }
    }

    afterEvaluate {
        if (project.plugins.hasPlugin("com.android.application")) {
            project.dependencies {
                // Hack around some version mismatches: https://stackoverflow.com/questions/75263047/duplicate-class-in-kotlin-android
                implementation(platform(libs.kotlin.bom))
            }
        }
    }

    tasks.withType(JavaCompile) {
        // gifencoder is a legacy project that has a ton of warnings and is basically never
        // modified, so we're not going to worry about cleaning it up.
        // Imgur uses generated code from dagger that has warnings.
        if ("gifencoder" != project.getName() && "imgur" != project.getName()) {
          options.compilerArgs.addAll([
            //Treat all warnings as errors.
            "-Werror",
            //Enable all warnings.
            "-Xlint:all",
            // Disable warnings about source 7 being obsolete.
            "-Xlint:-options",
            // Java expects every annotation to have a processor, but we use
            // javax.annotation.Nullable, which doesn't have one.
            "-Xlint:-processing",
            // See https://github.com/google/dagger/issues/945
            // and https://bugs.openjdk.java.net/browse/JDK-8190452
            "-Xlint:-classfile",
             // Disable deprecation warnings for ViewTarget/BaseTarget for now.
            "-Xlint:-deprecation",
          ])
        }
    }

    tasks.withType(Test) {
        testLogging {
            exceptionFormat = TestExceptionFormat.FULL
        }
    }

    // Avoid issues like #2452.
    tasks.withType(Jar) {
        duplicatesStrategy = DuplicatesStrategy.FAIL
    }

    apply plugin: 'checkstyle'

    checkstyle {
        toolVersion = '8.45.1'
    }

    checkstyle {
        configFile = rootProject.file('checkstyle.xml')
        configProperties.checkStyleConfigDir = rootProject.rootDir
    }

    task checkstyle(type: Checkstyle) {
        source 'src'
        include '**/*.java'
        exclude '**/gen/**'
        // Caught by the violations plugin.
        ignoreFailures = true

        // empty classpath
        classpath = files()
    }

    apply plugin: "se.bjurr.violations.violations-gradle-plugin"

    task violations(type: ViolationsTask) {
        minSeverity 
...[TRUNCATED]...
```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `CONTRIBUTING.md`
```markdown
# Contributing
Contributions of all types are welcome.
We use GitHub as our bug and feature tracker both for code and for other aspects of the library (documentation, the wiki, etc.).


## Asking Questions
The best way to ask general questions is to send an email to our [mailing list][2], or join [#glide-library on freenode.org][3].


## Filing issues
When in doubt, file an issue. We'd rather close a few duplicate issues than let a problem go unnoticed.
Similarly if you support a particular feature request, feel free to let us know by commenting on the issue or [subscribing][6] to the issue.

To file a new issue, please use our issue template and fill out the template as much as possible (remove irrelevant parts).
The more information you can provide, the more likely we are to be able help.


## Contributing code
Pull requests are welcome for all parts of the codebase, especially the integration libraries.
You can find instructions on building the project in [README.md][5].
Our code style is defined in Intellij project files in the repo and also by our Checkstyle config.
If you'd like to submit code, but can't get the style checks to pass, feel free to put up your pull request anyway and we can help you fix the style issues.
If you'd like to contribute code, you will need to sign [Google's individual contributor license agreement][4] which will be asked when you create the PR by [googlebot](https://github.com/googlebot) should you forget it.

## Labels
Labels on issues are managed by contributors, you don't have to worry about them. Here's a list of what they mean:

 * **bug**: feature that should work, but doesn't
 * **enhancement**: minor tweak/addition to existing behavior
 * **feature**: new behavior, bigger than enhancement, it gives more bang to Glide
 * **question**: no need to modify Glide to fix the issue, usually a usage problem
 * **reproducible**: has enough information to very easily reproduce, mostly in form of a small project in a GitHub repo
 * **repro-needed**: we need some code to be able to reproduce and debug locally, otherwise there's not much we can do
 * **duplicate**: there's another issue which already covers/tracks this
 * **wontfix**: working as intended, or won't be fixed due to compatibility or other reasons
 * **invalid**: there isn't enough information to make a verdict, or unrelated to Glide
 * **non-library**: issue is not in the core library code, but rather in documentation, samples, build process, releases
 * **v4**: problem originated in v4, or question about v4 (while v3 is in wide use)

*bug + enhancement: feature that doesn't work, but it's an edge case that either has a workaround or doesn't affect many users*


[1]: https://github.com/bumptech/glide/issues/new?body=**Glide%20Version**%3A%0A**Integration%20libraries**%3A%0A**Device/Android%20Version**%3A%0A**Issue%20details%20/%20Repro%20steps%20/%20Use%20case%20background**%3A%0A%0A**Glide%20load%20line**%3A%0A%60%60%60java%0AGlide.with%28...%29.....load%28...%29.....into%28...%29%3B%0A%60%60%60%0A%0A**Layout%20XML**%3A%0A%60%60%60xml%0A%3C...Layout%3E%0A%20%20%20%20%3CImageView%20android%3AscaleType%3D%22...%22%20...%20/%3E%0A%3C/..Layout%3E%0A%60%60%60%0A%0A**Stack%20trace%20/%20LogCat**%3A%0A%60%60%60ruby%0Apaste%20stack%20trace%20here%0A%60%60%60
[2]: https://groups.google.com/forum/#!forum/glidelibrary
[3]: http://webchat.freenode.net/?channels=glide-library
[4]: https://developers.google.com/open-source/cla/individual
[5]: https://github.com/bumptech/glide
[6]: https://help.github.com/articles/subscribing-to-conversations/

```

### Source: `README.md`
```markdown
Glide
=====

[![Maven Central](https://maven-badges.herokuapp.com/maven-central/com.github.bumptech.glide/glide/badge.svg)](https://maven-badges.herokuapp.com/maven-central/com.github.bumptech.glide/glide)
| [View Glide's documentation][20] | [简体中文文档][22] | [Report an issue with Glide][5]

Glide is a fast and efficient open source media management and image loading framework for Android that wraps media
decoding, memory and disk caching, and resource pooling into a simple and easy to use interface.

![](static/glide_logo.png)

Glide supports fetching, decoding, and displaying video stills, images, and animated GIFs. Glide includes a flexible API
that allows developers to plug in to almost any network stack. By default Glide uses a custom `HttpUrlConnection` based
stack, but also includes utility libraries plug in to Google's Volley project or Square's OkHttp library instead.

Glide's primary focus is on making scrolling any kind of a list of images as smooth and fast as possible, but Glide is
also effective for almost any case where you need to fetch, resize, and display a remote image.

Download
--------
For detailed instructions and requirements, see Glide's [download and setup docs page][28].

You can download a jar from GitHub's [releases page][1].

Or use Gradle:

```gradle
repositories {
  google()
  mavenCentral()
}

dependencies {
  implementation 'com.github.bumptech.glide:glide:5.0.5'
}
```

Or Maven:

```xml
<dependency>
  <groupId>com.github.bumptech.glide</groupId>
  <artifactId>glide</artifactId>
  <version>5.0.5</version>
</dependency>
```

For info on using the bleeding edge, see the [Snapshots][17] docs page.

R8 / Proguard
--------
The specific rules are [already bundled](library/proguard-rules.txt) into the aar which can be interpreted by R8 automatically

How do I use Glide?
-------------------
Check out the [documentation][20] for pages on a variety of topics, and see the [javadocs][3].

For Glide v3, see the [wiki][2].

Simple use cases will look something like this:

```java
// For a simple view:
@Override public void onCreate(Bundle savedInstanceState) {
  ...
  ImageView imageView = (ImageView) findViewById(R.id.my_image_view);

  Glide.with(this).load("https://goo.gl/gEgYUd").into(imageView);
}

// For a simple image list:
@Override public View getView(int position, View recycled, ViewGroup container) {
  final ImageView myImageView;
  if (recycled == null) {
    myImageView = (ImageView) inflater.inflate(R.layout.my_image_view, container, false);
  } else {
    myImageView = (ImageView) recycled;
  }

  String url = myUrls.get(position);

  Glide
    .with(myFragment)
    .load(url)
    .centerCrop()
    .placeholder(R.drawable.loading_spinner)
    .into(myImageView);

  return myImageView;
}
```

Status
------
Version 4 is now released and stable. Updates are released periodically with new features and bug fixes.

Comments/bugs/questions/pull requests are always welcome! Please read [CONTRIBUTING.md][5] on how to report issues.

Compatibility
-------------

 * **Minimum Android SDK**: Glide v4 requires a minimum API level of 14.
 * **Compile Android SDK**: Glide v4 requires you to compile against API 26 or later.

 If you need to support older versions of Android, consider staying on [Glide v3][14], which works on API 10, but is not actively maintained.

 * **OkHttp 3.x**: There is an optional dependency available called `okhttp3-integration`, see the [docs page][23].
 * **Volley**: There is an optional dependency available called `volley-integration`, see the [docs page][24].
 * **Round Pictures**: `CircleImageView`/`CircularImageView`/`RoundedImageView` are known to have [issues][18] with `TransitionDrawable` (`.crossFade()` with `.thumbnail()` or `.placeholder()`) and animated GIFs, use a [`BitmapTransformation`][19] (`.circleCrop()` will be available in v4) or `.dontAnimate()` to fix the issue.
 * **Huge Images** (maps, comic strips): Glide can load huge images by downsampling them, but does not support zooming and panning `ImageView`s as they require special resource optimizations (such as tiling) to work without `OutOfMemoryError`s.

Build
-----
Building Glide with gradle is fairly straight forward:

```shell
git clone https://github.com/bumptech/glide.git
cd glide
./gradlew jar
```

**Note**: Make sure your *Android SDK* has the *Android Support Repository* installed, and that your `$ANDROID_HOME` environment
variable is pointing at the SDK or add a `local.properties` file in the root project with a `sdk.dir=...` line.

Samples
-------
Follow the steps in the [Build](#build) section to set up the project and then:

```shell
./gradlew :samples:flickr:run
./gradlew :samples:giphy:run
./gradlew :samples:svg:run
./gradlew :samples:contacturi:run
```
You may also find precompiled APKs on the [releases page][1].

Development
-----------
Follow the steps in the [Build](#build) section to setup the project and then edit the files however you wish.
[Android Studio][26] cleanly imports both Glide's source and tests and is the recommended way to work with Glide.

To open the project in Android Studio:

1. Go to *File* menu or the *Welcome Screen*
2. Click on *Open...*
3. Navigate to Glide's root directory.
4. Select `setting.gradle`

For more details, see the [Contributing docs page][27].

Getting Help
------------
To report a specific problem or feature request, [open a new issue on Github][5]. For questions, suggestions, or
anything else, email [Glide's discussion group][6], or join our IRC channel: [irc.freenode.net#glide-library][13].

Contributing
------------
Before submitting pull requests, contributors must sign Google's [individual contributor license agreement][7].

Thanks
------
* The **Android team** and **Jake Wharton** for the [disk cache implementation][8] Glide's disk cache is based on.
* **Dave Smith** for the [GIF decoder gist][9] Glide's GIF decoder is based on.
* **Chris Banes** for his [gradle-mvn-push][10] script.
* **Corey Hall** for Glide's [amazing logo][11].
* Everyone who has contributed code and reported issues!

Author
------
Sam Judd - @sjudd on GitHub, @samajudd on Twitter

License
-------
BSD, part MIT and Apache 2.0. See the [LICENSE][16] file for details.

Disclaimer
---------
This is not an official Google product.

[1]: https://github.com/bumptech/glide/releases
[2]: https://github.com/bumptech/glide/wiki
[3]: https://bumptech.github.io/glide/ref/javadocs.html
[4]: https://www.jetbrains.com/idea/download/
[5]: https://github.com/bumptech/glide/blob/master/CONTRIBUTING.md
[6]: https://groups.google.com/forum/#!forum/glidelibrary
[7]: https://developers.google.com/open-source/cla/individual
[8]: https://github.com/JakeWharton/DiskLruCache
[9]: https://gist.github.com/devunwired/4479231
[10]: https://github.com/chrisbanes/gradle-mvn-push
[11]: static/glide_logo.png
[12]: https://github.com/bumptech/glide/wiki/Integration-Libraries
[13]: http://webchat.freenode.net/?channels=glide-library
[14]: https://github.com/bumptech/glide/tree/3.0
[15]: https://github.com/bumptech/glide/tree/master
[16]: https://github.com/bumptech/glide/blob/master/LICENSE
[17]: http://bumptech.github.io/glide/dev/snapshots.html
[18]: https://github.com/bumptech/glide/issues?q=is%3Aissue+CircleImageView+OR+CircularImageView+OR+RoundedImageView
[19]: https://github.com/wasabeef/glide-transformations
[20]: https://bumptech.github.io/glide/
[22]: https://muyangmin.github.io/glide-docs-cn/
[23]: http://bumptech.github.io/glide/int/okhttp3.html
[24]: http://bumptech.github.io/glide/int/volley.html
[25]: http://bumptech.github.io/glide/doc/download-setup.html#proguard
[26]: https://developer.android.com/studio/index.html
[27]: http://bumptech.github.io/glide/dev/contributing.html
[28]: http://bumptech.github.io/glide/doc/download-setup.html

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
