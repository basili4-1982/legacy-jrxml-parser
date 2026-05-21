package com.jaspersoft.jasperreports.legacy.xml;

import java.io.ByteArrayInputStream;
import java.util.Optional;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JRSimpleTemplate;
import net.sf.jasperreports.engine.JRTemplate;
import net.sf.jasperreports.engine.JasperReportsContext;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.ReportLoader;

public class LegacyXmlLoader implements ReportLoader {

    private static final LegacyXmlLoader INSTANCE = new LegacyXmlLoader();

    public static LegacyXmlLoader instance() {
        return INSTANCE;
    }

    @Override
    public Optional<JasperDesign> loadReport(JasperReportsContext context, byte[] data) throws JRException {
        boolean detectedLegacy = detectLegacyJRXML(data);
        if (detectedLegacy) {
            JasperDesign design = ReportXmlLoader.load(context, new ByteArrayInputStream(data));
            return Optional.of(design);
        }
        return Optional.empty();
    }

    @Override
    public Optional<JRTemplate> loadTemplate(JasperReportsContext context, byte[] data) {
        boolean detectedLegacy = detectLegacyTemplate(data);
        if (detectedLegacy) {
            JRTemplate template = TemplateXmlLoader.getInstance(context)
                .loadTemplate(new ByteArrayInputStream(data));
            return Optional.of(template);
        }
        return Optional.empty();
    }

    protected boolean detectLegacyJRXML(byte[] data) {
        return detectRootElement(data, "jasperReport",
            "http://jasperreports.sourceforge.net/jasperreports");
    }

    protected boolean detectLegacyTemplate(byte[] data) {
        return detectRootElement(data, "jasperTemplate",
            "http://jasperreports.sourceforge.net/jasperreports/template");
    }

    protected boolean detectRootElement(byte[] data, String elementName, String namespace) {
        // implementation is in the original JAR — we just compile against it
        return true;
    }
}
