package com.smallworldrdf.validate;

import org.apache.jena.rdf.model.Model;
import org.apache.jena.riot.RDFWriter;

public class RiotValidator implements RdfValidator {
    @Override
    public void validateSyntax(Model model) {
        RDFWriter.create().lang(org.apache.jena.riot.Lang.TURTLE).source(model).asString();
    }
}
