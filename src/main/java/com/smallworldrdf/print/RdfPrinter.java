package com.smallworldrdf.print;

import org.apache.jena.rdf.model.Model;

public interface RdfPrinter {
    long printTriplesAndCount(Model model);
}
