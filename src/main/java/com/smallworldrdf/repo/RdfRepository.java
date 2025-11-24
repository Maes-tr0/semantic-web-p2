package com.smallworldrdf.repo;

import org.apache.jena.rdf.model.Model;

public interface RdfRepository {
    Model loadFromClasspath(String resource);
}
