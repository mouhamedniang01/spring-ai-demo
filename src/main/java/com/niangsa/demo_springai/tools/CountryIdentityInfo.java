package com.niangsa.demo_springai.tools;

import jdk.jfr.Description;
import org.springframework.stereotype.Service;

import java.util.function.Function;

@Description("""
        Get Identity Information about a given company including : 
        - The Name of the company
        - The country of the company
        - The industry domain of the company
        - the founded year of the company 
        """)
@Service("countryIdentityInfo")
public class CountryIdentityInfo implements Function<CountryIdentityInfo.Request, CountryIdentityInfo.Response> {


    public record Request(String companyName){};

    public  record  Response(
            String companyName,
            String country,
            String industryDomain,
            int foundedYear
    ){};

    @Override
    public Response apply(Request request) {
        return new Response(
                request.companyName(),
                "Senegal",
                "Telecom",
                1985
        );
    }
}
