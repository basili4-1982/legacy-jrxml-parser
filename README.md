# LJP — Legacy JRXML Parser

**Open source fork of JasperReports Legacy JRXML parser (Digester-based) with license check removed.**

EPL 2.0 — Eclipse Public License.

## Why?

JasperReports 7.0.6 removed the Digester-based JRXML parser in favor of Jackson.
However, the Digester parser is still the most reliable way to load legacy (pre-7.x) JRXML files.

This fork removes the artificial `checkEnvironment()` limitation that required a commercial license
class (`com.jaspersoft.jasperreports.license.LicenseManager`) to be present in the classpath.

## Changes from original

- Removed `LicenseManager.checkEnvironment()` call in `LegacyXmlLoader.loadReport()` and `loadTemplate()`
- All other classes are identical to the original `jasperreports-legacy-jrxml-core-7.0.6.jar`

## Usage

```xml
<dependency>
    <groupId>io.github.open-report-engine</groupId>
    <artifactId>ljp</artifactId>
    <version>7.0.6</version>
</dependency>
```

Requires JasperReports 7.0.6 in the classpath.

## Build

```bash
mvn clean install -DskipTests
```

## License

EPL 2.0 (Eclipse Public License)
