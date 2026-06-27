# Technical System Context: netty/netty

**Repository URL:** https://github.com/netty/netty
**Primary Language:** Java
**Description:** Netty project - an event-driven asynchronous network application framework

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .devcontainer/
  - alpine/
  - centos7/
  - ubi9/
  - ubuntu/
- .fbprefs
- .gitattributes
- .github/
  - CONTRIBUTING.md
  - ISSUE_TEMPLATE.md
  - PULL_REQUEST_TEMPLATE.md
  - actions/
  - scripts/
  - workflows/
- .gitignore
- .mvn/
  - wrapper/
- Brewfile
- CONTRIBUTING.md
- LICENSE.txt
- NOTICE.txt
- README.md
- all/
  - pom.xml
- bom/
  - pom.xml
- buffer/
  - pom.xml
  - src/
- codec-base/
  - pom.xml
  - src/
- codec-classes-quic/
  - pom.xml
  - src/
- codec-compression/
  - pom.xml
  - src/
- codec-dns/
  - pom.xml
  - src/
- codec-haproxy/
  - pom.xml
  - src/
- codec-http/
  - pom.xml
  - src/
- codec-http2/
  - pom.xml
  - src/
- codec-http3/
  - README.md
  - pom.xml
  - src/
- codec-marshalling/
  - pom.xml
  - src/
- codec-memcache/
  - pom.xml
  - src/
- codec-mqtt/
  - pom.xml
  - src/
- codec-native-quic/
  - pom.xml
  - src/
- codec-protobuf/
  - pom.xml
  - src/
- codec-redis/
  - pom.xml
  - src/
- codec-smtp/
  - pom.xml
  - src/
- codec-socks/
  - pom.xml
  - src/
- codec-stomp/
  - pom.xml
  - src/
- codec-xml/
  - pom.xml
  - src/
- codec/
  - pom.xml
- common/
  - pom.xml
  - src/
- dev-tools/
  - pom.xml
  - src/
- docker/
  - Dockerfile.al2023
  - Dockerfile.centos6
  - Dockerfile.centos7
  - Dockerfile.cross_compile_aarch64
  - Dockerfile.cross_compile_riscv64
  - README.md
  - docker-compose.al2023.yaml
  - docker-compose.centos-6.18.yaml
  - docker-compose.centos-7.111.yaml
  - docker-compose.centos-7.117.yaml
  - docker-compose.centos-7.18.yaml
  - docker-compose.centos-7.21.yaml
  - docker-compose.centos-7.24.yaml
  - docker-compose.centos-7.25.yaml
  - docker-compose.centos-7.26.yaml
  - docker-compose.centos-7.cross.yaml
  - docker-compose.centos-7.graalvm121.yaml
  - docker-compose.centos-7.yaml
  - docker-compose.ubuntu-20.04.cross.yaml
  - docker-compose.yaml
- example/
  - .gitignore
  - pom.xml
  - src/
- handler-proxy/
  - pom.xml
  - src/
- handler-ssl-ocsp/
  - pom.xml
  - src/
- handler/
  - pom.xml
  - src/
- jfr-stub/
  - pom.xml
  - src/
- license/
  - LICENSE.aalto-xml.txt
  - LICENSE.base64.txt
  - LICENSE.boringssl.txt
  - LICENSE.bouncycastle.txt
  - LICENSE.brotli4j.txt
  - LICENSE.caliper.txt
  - LICENSE.commons-lang.txt
  - LICENSE.commons-logging.txt
  - LICENSE.compress-lzf.txt
  - LICENSE.dnsinfo.txt
  - LICENSE.harmony.txt
  - LICENSE.hpack.txt
  - LICENSE.hyper-hpack.txt
  - LICENSE.jboss-marshalling.txt
  - LICENSE.jbzip2.txt
  - LICENSE.jctools.txt
  - LICENSE.jfastlz.txt
  - LICENSE.jsr166y.txt
  - LICENSE.jzlib.txt
  - LICENSE.libdivsufsort.txt
  - LICENSE.log4j.txt
  - LICENSE.lz4.txt
  - LICENSE.lzma-java.txt
  - LICENSE.mvn-wrapper.txt
  - LICENSE.nghttp2-hpack.txt
  - LICENSE.protobuf.txt
  - LICENSE.quiche.txt
  - LICENSE.slf4j.txt
  - LICENSE.snappy.txt
  - LICENSE.webbit.txt
  - LICENSE.zstd-jni.txt
  - NOTICE.harmony.txt
- microbench/
  - README.md
  - pom.xml
  - src/
- mvnw
- mvnw.cmd
- nohttp-checkstyle-suppressions.xml
- nohttp-checkstyle.xml
- pkitesting/
  - pom.xml
  - src/
- pom.xml
- resolver-dns-classes-macos/
  - pom.xml
  - src/
- resolver-dns-native-macos/
  - pom.xml
  - src/
- resolver-dns/
  - pom.xml
  - src/
- resolver/
  - pom.xml
  - src/
- run-example.sh
- scripts/
  - finish_release.sh
  - generate_docs.sh
  - list_staged_release.sh
- testsuite-autobahn/
  - pom.xml
  - src/
- testsuite-common/
  - pom.xml
  - src/
- testsuite-http2/
  - pom.xml
  - src/
- testsuite-jpms/
  - README.md
  - pom.xml
  - src/
- testsuite-karaf/
  - README.md
  - pom.xml
  - src/
- testsuite-native-image-client-runtime-init/
  - pom.xml
  - src/
- testsuite-native-image-client/
  - pom.xml
  - src/
- testsuite-native-image/
  - pom.xml
  - src/
  - verify-native-image.sh
- testsuite-native/
  - pom.xml
  - src/
- testsuite-osgi/
  - pom.xml
  - src/
- testsuite-shading/
  - pom.xml
  - src/
- testsuite/
  - .gitignore
  - pom.xml
  - src/
- transport-blockhound-tests/
  - pom.xml
  - src/
- transport-classes-epoll/
  - pom.xml
  - src/
- transport-classes-io_uring/
  - pom.xml
  - src/
- transport-classes-kqueue/
  - pom.xml
  - src/
- transport-native-epoll/
  - README.md
  - pom.xml
  - src/
- transport-native-io_uring/
  - README.md
  - pom.xml
  - src/
- transport-native-kqueue/
  - pom.xml
  - src/
- transport-native-unix-common-tests/
  - pom.xml
  - src/
- transport-native-unix-common/
  - Makefile
  - pom.xml
  - src/
- transport-rxtx/
  - pom.xml
  - src/
- transport-sctp/
  - pom.xml
  - src/
- transport-udt/
  - .gitignore
  - pom.xml
  - src/
- transport/
  - pom.xml
  - src/
- varhandle-stub/
  - pom.xml
  - src/
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `pom.xml`
```xml
<?xml version="1.0" encoding="UTF-8"?>
<!--
  ~ Copyright 2012 The Netty Project
  ~
  ~ The Netty Project licenses this file to you under the Apache License,
  ~ version 2.0 (the "License"); you may not use this file except in compliance
  ~ with the License. You may obtain a copy of the License at:
  ~
  ~   https://www.apache.org/licenses/LICENSE-2.0
  ~
  ~ Unless required by applicable law or agreed to in writing, software
  ~ distributed under the License is distributed on an "AS IS" BASIS, WITHOUT
  ~ WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied. See the
  ~ License for the specific language governing permissions and limitations
  ~ under the License.
  -->
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/maven-v4_0_0.xsd">

  <modelVersion>4.0.0</modelVersion>
  <parent>
    <groupId>org.sonatype.oss</groupId>
    <artifactId>oss-parent</artifactId>
    <version>9</version>
  </parent>

  <groupId>io.netty</groupId>
  <artifactId>netty-parent</artifactId>
  <packaging>pom</packaging>
  <version>4.2.13.Final-SNAPSHOT</version>

  <name>Netty</name>
  <url>https://netty.io/</url>
  <description>
    Netty is an asynchronous event-driven network application framework for
    rapid development of maintainable high performance protocol servers and
    clients.
  </description>

  <organization>
    <name>The Netty Project</name>
    <url>https://netty.io/</url>
  </organization>

  <licenses>
    <license>
      <name>Apache License, Version 2.0</name>
      <url>https://www.apache.org/licenses/LICENSE-2.0</url>
    </license>
  </licenses>
  <inceptionYear>2008</inceptionYear>

  <scm>
    <url>https://github.com/netty/netty</url>
    <connection>scm:git:git://github.com/netty/netty.git</connection>
    <developerConnection>scm:git:ssh://git@github.com/netty/netty.git</developerConnection>
    <tag>HEAD</tag>
  </scm>

  <developers>
    <developer>
      <id>netty.io</id>
      <name>The Netty Project Contributors</name>
      <email>netty@googlegroups.com</email>
      <url>https://netty.io/</url>
      <organization>The Netty Project</organization>
      <organizationUrl>https://netty.io/</organizationUrl>
    </developer>
  </developers>

  <distributionManagement>
    <snapshotRepository>
      <name>Central Portal Snapshots</name>
      <id>central-portal-snapshots</id>
      <url>https://central.sonatype.com/repository/maven-snapshots/</url>
    </snapshotRepository>
  </distributionManagement>

  <profiles>
    <profile>
      <id>aggregate</id>
      <properties>
        <checkstyle.skip>true</checkstyle.skip>
        <javadocTestsuiteSkip>true</javadocTestsuiteSkip>
      </properties>
      <build>
        <plugins>
          <plugin>
            <groupId>org.apache.maven.plugins</groupId>
            <artifactId>maven-javadoc-plugin</artifactId>
            <version>3.11.2</version>
            <executions>
              <execution>
                <id>aggregate</id>
                <goals>
                  <goal>aggregate</goal>
                </goals>
              </execution>
            </executions>
            <configuration>
              <legacyMode>true</legacyMode>
              <skippedModules>
                netty-all,netty-bom,netty-testsuite,netty-testsuite-autobahn,testsuite-common,netty-testsuite-http2,
                netty-testsuite-native,netty-testsuite-native-image,netty-testsuite-native-image-client,
                netty-testsuite-native-image-client-runtime-init,netty-testsuite-osgi,netty-testsuite-shading,
                netty-transport-blockhound-tests,netty-transport-native-unix-common-tests,netty-microbench,
                netty-dev-tools,netty-example,testsuite-jpms,netty-jfr-stub,netty-varhandle-stub
              </skippedModules>
              <sourceFileExcludes>
                <exclude>**/com/sun/**/*.java</exclude>
                <exclude>**/example/**/*.java</exclude>
                <exclude>**/testsuite/**/*.java</exclude>
                <exclude>**/microbench/**/*.java</exclude>
                <exclude>**/microbenchmark/**/*.java</exclude>
                <exclude>**/generated/**/*.java</exclude>
                <exclude>**/*Benchmark.java</exclude>
                <exclude>**/*Bench.java</exclude>
                <exclude>**/*Test.java</exclude>
              </sourceFileExcludes>
              <docfilessubdirs>true</docfilessubdirs>
              <outputDirectory>${project.build.directory}/api</outputDirectory>
              <overview>${project.basedir}/src/javadoc/overview.html</overview>
              <doctitle>Netty API Reference (${project.version})</doctitle>
              <windowtitle>Netty API Reference (${project.version})</windowtitle>
              <detectJavaApiLink>false</detectJavaApiLink>
              <release>${javadoc.release}</release>
              <source>${javadoc.source}</source>
              <links>
                <link>https://docs.oracle.com/javase/8/docs/api/</link>
                <link>https://developers.google.com/protocol-buffers/docs/reference/java/</link>
                <link>https://www.slf4j.org/apidocs/</link>
              </links>
              <groups>
                <group>
                  <title>Low-level data representation</title>
                  <packages>io.netty.buffer*</packages>
                </group>
                <group>
                  <title>Central interface for all I/O operations</title>
                  <packages>io.netty.channel*</packages>
                </group>
                <group>
                  <title>Client &amp; Server bootstrapping utilities</title>
                  <packages>io.netty.bootstrap*</packages>
                </group>
                <group>
                  <title>Reusable I/O event interceptors</title>
                  <packages>io.netty.handler*</packages>
            
...[TRUNCATED]...
```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `CONTRIBUTING.md`
```markdown
## How to submit a bug report

Please ensure to specify the following:

* Netty version (e.g. 4.0.17.Final)
* Contextual information (e.g. what you were trying to achieve with Netty)
* Simplest possible steps to reproduce
  * More complex the steps are, lower the priority will be.
  * A pull request with failing JUnit test case is most preferred, although it's OK to paste the test case into the issue description.
* Anything that might be relevant in your opinion, such as:
  * JDK/JRE version or the output of `java -version`
  * Operating system and the output of `uname -a`
  * Network configuration


### Example

```
Netty version: 4.0.17.Final

Context:
I encountered an exception which looks suspicious while load-testing my Netty-based Thrift server implementation.

Steps to reproduce:
1. ...
2. ...
3. ...
4. ...

$ java -version
java version "1.7.0_51"
Java(TM) SE Runtime Environment (build 1.7.0_51-b13)
Java HotSpot(TM) 64-Bit Server VM (build 24.51-b03, mixed mode)

Operating system: Ubuntu Linux 13.04 64-bit

$ uname -a
Linux infinity 3.10.32-1-lts #1 SMP Sun Feb 23 09:44:24 CET 2014 x86_64 GNU/Linux

My system has IPv6 disabled.
```

## How to contribute your work

Before submitting a pull request or push a commit, please read [our developer guide](https://netty.io/wiki/developer-guide.html).


```

### Source: `README.md`
```markdown
![Build project](https://github.com/netty/netty/workflows/Build%20project/badge.svg)
[![LFX Health Score](https://insights.linuxfoundation.org/api/badge/health-score?project=netty)](https://insights.linuxfoundation.org/project/netty)

# Netty Project

Netty is an asynchronous event-driven network application framework for rapid development of maintainable high performance protocol servers & clients.

## Links

* [Web Site](https://netty.io/)
* [Downloads](https://netty.io/downloads.html)
* [Documentation](https://netty.io/wiki/)
* [@netty_project](https://twitter.com/netty_project)
* [Official Discord server](https://discord.gg/q4aQ2XjaCa)
* [Modular Netty guide](testsuite-jpms/README.md)

## How to build

For the detailed information about building and developing Netty, please visit [the developer guide](https://netty.io/wiki/developer-guide.html).  This page only gives very basic information.

You require the following to build Netty:

* Latest stable [OpenJDK 8](https://adoptium.net/)
* Latest stable [Apache Maven](https://maven.apache.org/)
* If you are on Linux or MacOS, you need [additional development packages](https://netty.io/wiki/native-transports.html) installed on your system, because you'll build the native transport.

Note that this is build-time requirement.  JDK 5 (for 3.x) or 6 (for 4.0+ / 4.1+) is enough to run your Netty-based application.

## Branches to look

Development of all versions takes place in each branch whose name is identical to `<majorVersion>.<minorVersion>`.  For example, the development of 3.9 and 4.1 resides in [the branch '3.9'](https://github.com/netty/netty/tree/3.9) and [the branch '4.1'](https://github.com/netty/netty/tree/4.1) respectively.

## Usage with JDK 9+

You can read the [Modular Netty guide](testsuite-jpms/README.md) to learn more about using Netty with the Java Platform Module System, the guide 
contains a user section and a developer section for Netty contributors.

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
