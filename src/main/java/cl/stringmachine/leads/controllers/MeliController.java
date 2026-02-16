package cl.stringmachine.leads.controllers;

import cl.stringmachine.leads.dtos.LeadResponse;
import cl.stringmachine.leads.dtos.MeliInput;
import cl.stringmachine.leads.services.MeliService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;

@Controller
public class MeliController {

    private final MeliService meliService;

    public MeliController(MeliService meliService) {
        this.meliService = meliService;
    }

    @MutationMapping
    public LeadResponse insertMeliLead(@Argument MeliInput input) {
        return meliService.insertMeliLead(input);
    }
}