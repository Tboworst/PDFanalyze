package com.Tboworst.service;

import org.springframework.stereotype.Service;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import java.io.IOException;
import java.io.InputStream;

@Service
public class PdfExtractor {

    // method to extract the txt from the pdf
    // input stream object as the parameter
    public String extractText(InputStream inputStream){
    // we first check if the inputstream is empty
        if(inputStream == null)
        {
            return "";
        }
        // loading the PDDocument, but first creating it
        try( PDDocument document = PDDocument.load(inputStream)){
            //create a text splitter object from PDF stripper
            PDFTextStripper stripper = new PDFTextStripper();
            return stripper.getText(document);
        } catch (IOException e) {
            e.printStackTrace();
            return "";
        }
    }
}
