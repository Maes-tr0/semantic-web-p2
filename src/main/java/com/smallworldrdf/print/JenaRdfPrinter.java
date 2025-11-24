package com.smallworldrdf.print;

import org.apache.jena.rdf.model.*;

public class JenaRdfPrinter implements RdfPrinter {
    @Override
    public long printTriplesAndCount(Model model) {
        long count = 0;
        StmtIterator it = model.listStatements();
        try {
            while (it.hasNext()) {
                Statement st = it.next();
                RDFNode obj = st.getObject();
                String o = obj.isLiteral() ? literalToString(obj.asLiteral()) : obj.toString();
                System.out.println(st.getSubject() + "  " + st.getPredicate() + "  " + o);
                count++;
            }
        } finally {
            it.close();
        }
        System.out.println("Total triples: " + count);
        return count;
    }

    private static String literalToString(Literal lit) {
        String lex = lit.getLexicalForm();
        String dt = lit.getDatatypeURI();
        String lang = lit.getLanguage();
        if (lang != null && !lang.isEmpty()) return "\"" + lex + "\"@" + lang;
        if (dt != null) return "\"" + lex + "\"^^<" + dt + ">";
        return "\"" + lex + "\"";
    }
}
