package cl.stringmachine.leads.controllers;

import cl.stringmachine.leads.dtos.LeadResponse;
import cl.stringmachine.leads.dtos.MetaInput;
import cl.stringmachine.leads.services.MetaService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;

@Controller
public class MetaController {

    private final MetaService metaService;

    public MetaController(MetaService metaService) {
        this.metaService = metaService;
    }

    @MutationMapping
    public LeadResponse insertMetaLead(@Argument MetaInput input) {
        return metaService.insertMetaLead(input);
    }
}
