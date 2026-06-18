/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/WebServices/JerseyClient.java to edit this template
 */
package client;

import jakarta.ws.rs.ClientErrorException;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.WebTarget;

/**
 * Jersey REST client generated for REST resource:AdminResource [admin]<br>
 * USAGE:
 * <pre>
 *        adminclient client = new adminclient();
 *        Object response = client.XXX(...);
 *        // do whatever with response
 *        client.close();
 * </pre>
 *
 * @author TUF
 */
public class adminclient {

    private WebTarget webTarget;
    private Client client;
    private static final String BASE_URI = "http://localhost:8080/TOURPROJECT/resources";

    public adminclient() {
        client = jakarta.ws.rs.client.ClientBuilder.newClient();
        webTarget = client.target(BASE_URI).path("admin");
    }

    public String updateState(String stateId, String countryId, String name) throws ClientErrorException {
        return webTarget.path(java.text.MessageFormat.format("updatestate/{0}/{1}/{2}", new Object[]{stateId, countryId, name})).request().put(null, String.class);
    }

    public String addCountry(String name) throws ClientErrorException {
        return webTarget.path(java.text.MessageFormat.format("addcountry/{0}", new Object[]{name})).request().post(null, String.class);
    }

    public String updateCountry(String id, String name) throws ClientErrorException {
        return webTarget.path(java.text.MessageFormat.format("updatecountry/{0}/{1}", new Object[]{id, name})).request().put(null, String.class);
    }

    public <T> T getStatesByCountry(Class<T> responseType, String countryId) throws ClientErrorException {
        WebTarget resource = webTarget;
        resource = resource.path(java.text.MessageFormat.format("states/{0}", new Object[]{countryId}));
        return resource.request(jakarta.ws.rs.core.MediaType.APPLICATION_JSON).get(responseType);
    }

    public String getXml() throws ClientErrorException {
        WebTarget resource = webTarget;
        return resource.request(jakarta.ws.rs.core.MediaType.APPLICATION_XML).get(String.class);
    }

    public String removeState(String stateId, String countryId) throws ClientErrorException {
        return webTarget.path(java.text.MessageFormat.format("removestate/{0}/{1}", new Object[]{stateId, countryId})).request().delete(String.class);
    }

    public String removeCountry(String id) throws ClientErrorException {
        return webTarget.path(java.text.MessageFormat.format("removecountry/{0}", new Object[]{id})).request().delete(String.class);
    }

    public String addState(String countryId, String name) throws ClientErrorException {
        return webTarget.path(java.text.MessageFormat.format("addstate/{0}/{1}", new Object[]{countryId, name})).request().post(null, String.class);
    }

    public void putXml(Object requestEntity) throws ClientErrorException {
        webTarget.request(jakarta.ws.rs.core.MediaType.APPLICATION_XML).put(jakarta.ws.rs.client.Entity.entity(requestEntity, jakarta.ws.rs.core.MediaType.APPLICATION_XML));
    }

    public void close() {
        client.close();
    }
    
}
