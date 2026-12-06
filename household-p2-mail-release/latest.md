# household-p2-mail-release: failure

- commit: 8c62cbb458eeeaf7720e9b3c9788ecb998a30d26
- ref: p2-mail
- run: https://github.com/plentysoftware/plenty-mail/actions/runs/47620844669
- time: 2026-12-06T07:19:41Z

## Errors
```
FAILURE: Build failed with an exception.

* What went wrong:
Could not determine the dependencies of task ':plenty-apps:commons:bundleLibCompileToJarRelease'.
> Could not create task ':plenty-apps:commons:kspReleaseKotlin'.
   > Project ':plenty-apps:commons' cannot access task dependencies directly

```
## End of the log
```
To honour the JVM settings for this build a single-use Daemon process will be forked. For more on this, please refer to https://docs.gradle.org/9.7.0/userguide/gradle_daemon.html#sec:disabling_the_daemon in the Gradle documentation.
Daemon will be stopped at the end of the build 
Isolated Projects is an incubating feature.
Calculating task graph as no cached configuration is available for tasks: :app-thunderbird:assembleFossRelease
Type-safe project accessors is an incubating feature.
> Task :build-plugin:plugin:checkKotlinGradlePluginConfigurationErrors SKIPPED
> Task :build-plugin:checkKotlinGradlePluginConfigurationErrors SKIPPED
> Task :build-plugin:extractPrecompiledScriptPluginPlugins FROM-CACHE
> Task :build-plugin:generateScriptPluginAdapters FROM-CACHE
> Task :build-plugin:pluginDescriptors
> Task :build-plugin:processResources
> Task :build-plugin:plugin:compileKotlin FROM-CACHE
> Task :build-plugin:plugin:compileJava NO-SOURCE
> Task :build-plugin:plugin:pluginDescriptors
> Task :build-plugin:plugin:processResources
> Task :build-plugin:plugin:classes
> Task :build-plugin:plugin:jar
> Task :build-plugin:generateExternalPluginSpecBuilders FROM-CACHE
> Task :build-plugin:compilePluginsBlocks FROM-CACHE
> Task :build-plugin:generatePrecompiledScriptPluginAccessors FROM-CACHE
> Task :build-plugin:compileKotlin FROM-CACHE
> Task :build-plugin:compileJava NO-SOURCE
> Task :build-plugin:classes
> Task :build-plugin:jar

> Configure project :app-common
WARNING: The option setting 'android.enableJetifier=true' is deprecated.
The current default is 'false'.
It will be removed in version 10.0 of the Android Gradle plugin.
Add android.sync.suppressAgpWarnings=UNSUPPORTED_PROJECT_OPTION_USE to the gradle.properties file to suppress this warning.

> Configure project :app-k9mail
Signing properties file not found: /home/runner/work/plenty-mail/plenty-mail/.signing/k9.release.signing.properties
Signing config not created for release

> Configure project :app-thunderbird
Signing properties file not found: /home/runner/work/plenty-mail/plenty-mail/.signing/tb.release.upload.properties
Signing config not created for release
Signing properties file not found: /home/runner/work/plenty-mail/plenty-mail/.signing/tb.beta.upload.properties
Signing config not created for beta
Signing properties file not found: /home/runner/work/plenty-mail/plenty-mail/.signing/tb.daily.upload.properties
Signing config not created for daily

> Configure project :plenty-apps:commons
WARNING: The option setting 'android.enableJetifier=true' is deprecated.
The current default is 'false'.
It will be removed in version 10.0 of the Android Gradle plugin.
Add android.sync.suppressAgpWarnings=UNSUPPORTED_PROJECT_OPTION_USE to the gradle.properties file to suppress this warning.
gradle/actions: Writing build results to /home/runner/work/_temp/.gradle-actions/build-results/__run_3-1796541534105.json

1 problem was found storing the configuration cache.
- Plugin 'com.android.internal.library': Project ':plenty-apps:commons' cannot access task dependencies directly

See the complete report at file:///home/runner/work/plenty-mail/plenty-mail/build/reports/configuration-cache/22mitp4n7z3h8tc210eelcpou/c21e8dwjtxoattks6z2z82jj9/configuration-cache-report.html

[Incubating] Problems report is available at: file:///home/runner/work/plenty-mail/plenty-mail/build/reports/problems/problems-report.html

FAILURE: Build failed with an exception.

* What went wrong:
Could not determine the dependencies of task ':plenty-apps:commons:bundleLibCompileToJarRelease'.
> Could not create task ':plenty-apps:commons:kspReleaseKotlin'.
   > Project ':plenty-apps:commons' cannot access task dependencies directly

* Try:
> Run with --stacktrace option to get the stack trace.
> Run with --info or --debug option to get more log output.
> Run with --scan to get full insights from a Build Scan (powered by Develocity).
> Get more help at https://help.gradle.org.

Deprecated Gradle features were used in this build, making it incompatible with Gradle 10.

You can use '--warning-mode all' to show the individual deprecation warnings and determine if they come from your own scripts or plugins.

For more on this, please refer to https://docs.gradle.org/9.7.0/userguide/command_line_interface.html#sec:command_line_warnings in the Gradle documentation.

BUILD FAILED in 48s
13 actionable tasks: 6 executed, 7 from cache
Configuration cache entry discarded with 1 problem.
```
