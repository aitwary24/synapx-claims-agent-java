package com.synapx.claims.rules;

import com.synapx.claims.model.ClaimData;

import java.util.*;

public class RoutingEngine {

    private static final List<String> mandatory = Arrays.asList(
            "policyNumber","date","description","estimatedDamage","claimType"
    );

    public static ClaimData process(Map<String,String> fields){

        ClaimData out = new ClaimData();
        out.extractedFields.putAll(fields);

        for(String m: mandatory){
            if(fields.get(m)==null || fields.get(m).isEmpty()){
                out.missingFields.add(m);
            }
        }

        if(!out.missingFields.isEmpty()){
            out.recommendedRoute="Manual Review";
            out.reasoning="Missing mandatory fields";
            return out;
        }

        String desc = fields.get("description").toLowerCase();

        if(desc.contains("fraud")||desc.contains("staged")||desc.contains("inconsistent")){
            out.recommendedRoute="Investigation Flag";
            out.reasoning="Suspicious content detected";
            return out;
        }

        if(fields.get("claimType").equals("injury")){
            out.recommendedRoute="Specialist Queue";
            out.reasoning="Injury claim";
            return out;
        }

        double amount = Double.parseDouble(fields.get("estimatedDamage").replaceAll("[^0-9]",""));

        if(amount < 25000){
            out.recommendedRoute="Fast-track";
            out.reasoning="Low damage amount";
        }else{
            out.recommendedRoute="Manual Review";
            out.reasoning="High damage amount";
        }

        return out;
    }
}

