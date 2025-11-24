package com.smallworldrdf.validate;

import org.apache.jena.rdf.model.Model;

public interface RdfValidator {
    void validateSyntax(Model model);
}
