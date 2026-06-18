/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/WebServices/GenericResource.java to edit this template
 */
package rest;

import ejb.AdminBeanLocal;
import entity.State;
import jakarta.ejb.EJB;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.UriInfo;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.MediaType;
import java.util.Collection;

/**
 * REST Web Service
 *
 * @author TUF
 */
@Path("admin")
//@RequestScoped
public class AdminResource {

    @Context
    private UriInfo context;
    // explicit module lookup (works for same-WAR beans)
    @EJB(lookup = "java:module/AdminBean")
     
    private AdminBeanLocal adminBean;

    // -------- COUNTRY --------
    @POST
    @Path("addcountry/{name}")
    public String addCountry(@PathParam("name") String name) {
        adminBean.addCountry(name);
        return "Country added: " + name;
    }

    @PUT
    @Path("updatecountry/{id}/{name}")
    public String updateCountry(@PathParam("id") Integer id, @PathParam("name") String name) {
        adminBean.updateCountry(id, name);
        return "Country updated: " + name;
    }

    @DELETE
    @Path("removecountry/{id}")
    public String removeCountry(@PathParam("id") Integer id) {
        adminBean.removeCountry(id);
        return "Country removed with ID: " + id;
    }

    // -------- STATE --------
    @POST
    @Path("addstate/{countryId}/{name}")
    public String addState(@PathParam("countryId") Integer countryId, @PathParam("name") String name) {
        adminBean.addStateToCountry(name, countryId);
        return "State added: " + name + " to Country ID: " + countryId;
    }

    @PUT
    @Path("updatestate/{stateId}/{countryId}/{name}")
    public String updateState(@PathParam("stateId") Integer stateId, @PathParam("countryId") Integer countryId, @PathParam("name") String name) {
        adminBean.updateStateInCountry(stateId, name, countryId);
        return "State updated: " + name;
    }

    @GET
    @Path("states/{countryId}")
    @Produces(MediaType.APPLICATION_JSON)
    public Collection<State> getStatesByCountry(@PathParam("countryId") Integer countryId) {
        return adminBean.getStatesByCountry(countryId);
    }

    @DELETE
    @Path("removestate/{stateId}/{countryId}")
    public String removeState(@PathParam("stateId") Integer stateId, @PathParam("countryId") Integer countryId) {
        adminBean.removeStateFromCountry(stateId, countryId);
        return "State removed with ID: " + stateId;
    }

    public AdminResource() {
    }

    /**
     * Retrieves representation of an instance of rest.AdminResource
     * @return an instance of java.lang.String
     */
//    @GET
//    @Produces(MediaType.APPLICATION_XML)
//    public String getXml() {
//        //TODO return proper representation object
//        throw new UnsupportedOperationException();
//    }
//
//    /**
//     * PUT method for updating or creating an instance of AdminResource
//     * @param content representation for the resource
//     */
//    @PUT
//    @Consumes(MediaType.APPLICATION_XML)
//    public void putXml(String content) {
//    }
}
