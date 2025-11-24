package com.smallworldrdf;

import com.smallworldrdf.print.JenaRdfPrinter;
import com.smallworldrdf.print.RdfPrinter;
import com.smallworldrdf.repo.JenaRdfRepository;
import com.smallworldrdf.repo.RdfRepository;
import com.smallworldrdf.validate.RdfValidator;
import com.smallworldrdf.validate.RiotValidator;
import org.apache.jena.rdf.model.Model;

public class App {
    public static void main(String[] args) {
        RdfRepository repo = new JenaRdfRepository();
        RdfValidator validator = new RiotValidator();
        RdfPrinter printer = new JenaRdfPrinter();

        Model model = repo.loadFromClasspath("smallworld.ttl");
        validator.validateSyntax(model);
        System.out.println("RDF syntax OK");

        long n = printer.printTriplesAndCount(model);

        if (n < 30) throw new IllegalStateException("Triples < 30: " + n);
    }
}
