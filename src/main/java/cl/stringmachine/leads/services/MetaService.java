package cl.stringmachine.leads.services;

import cl.stringmachine.leads.dtos.LeadResponse;
import cl.stringmachine.leads.dtos.MetaInput;
import org.springframework.stereotype.Service;

@Service
public class MetaService {

    public LeadResponse insertMetaLead(MetaInput input) {
        return new LeadResponse("success",
                new LeadResponse.LeadData("meta-" + input.id(), input.firstName() + " " + input.lastName()));
    }
}
