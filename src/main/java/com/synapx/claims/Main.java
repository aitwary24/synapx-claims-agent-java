package com.synapx.claims;

import com.synapx.claims.parser.FnolExtractor;
import com.synapx.claims.rules.RoutingEngine;
import com.synapx.claims.model.ClaimData;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Map;

public class Main {

    public static void main(String[] args) throws Exception {

        if (args.length == 0) {
            System.out.println("Provide FNOL PDF path");
            return;
        }

        Map<String, String> fields = FnolExtractor.extract(args[0]);

        ClaimData result = RoutingEngine.process(fields);

        ObjectMapper mapper = new ObjectMapper();

        System.out.println(
                mapper.writerWithDefaultPrettyPrinter().writeValueAsString(result)
        );
    }
}
