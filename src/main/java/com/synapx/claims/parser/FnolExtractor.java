package com.synapx.claims.parser;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import java.io.File;
import java.util.*;

public class FnolExtractor {

    public static Map<String, String> extract(String path) throws Exception {

        PDDocument doc = PDDocument.load(new File(path));
        String text = new PDFTextStripper().getText(doc);
        doc.close();

        Map<String, String> fields = new HashMap<>();

        fields.put("policyNumber", find(text, "POLICY NUMBER"));
        fields.put("date", find(text, "DATE OF LOSS"));
        fields.put("description", find(text, "DESCRIPTION OF ACCIDENT"));
        fields.put("estimatedDamage", find(text, "ESTIMATE AMOUNT"));
        fields.put("claimType", text.toLowerCase().contains("injured") ? "injury" : "vehicle");

        return fields;
    }

    private static String find(String text, String key) {
        int i = text.indexOf(key);
        if (i == -1) return null;
        String[] lines = text.substring(i).split("\n");
        return lines.length > 1 ? lines[1].trim() : null;
    }
}

