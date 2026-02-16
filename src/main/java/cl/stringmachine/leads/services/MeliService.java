package cl.stringmachine.leads.services;

import cl.stringmachine.leads.dtos.LeadResponse;
import cl.stringmachine.leads.dtos.MeliInput;
import org.springframework.stereotype.Service;

@Service
public class MeliService {

    public LeadResponse insertMeliLead(MeliInput input) {
        return new LeadResponse("success", new LeadResponse.LeadData("meli-" + input.id(), input.name()));
    }
}
