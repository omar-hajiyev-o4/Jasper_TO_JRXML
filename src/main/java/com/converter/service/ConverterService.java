package com.converter.service;

import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.engine.xml.JRXmlWriter;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;

@Service
public class ConverterService {

    /**
     * Converts a compiled Jasper report (.jasper) to its XML design (.jrxml)
     *
     * @param inputStream The input stream of the .jasper file
     * @return The byte array containing the .jrxml content
     * @throws Exception if conversion fails
     */
    public byte[] convertJasperToJrxml(InputStream inputStream) throws Exception {
        // Load the compiled report object (.jasper)
        JasperReport jasperReport = (JasperReport) JRLoader.loadObject(inputStream);

        // Prepare a stream to write the XML content
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        // Write the report object back to XML format (.jrxml)
        JRXmlWriter.writeReport(jasperReport, outputStream, "UTF-8");

        return outputStream.toByteArray();
    }
}
