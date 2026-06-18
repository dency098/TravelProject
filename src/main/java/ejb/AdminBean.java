/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatelessEjbClass.java to edit this template
 */
package ejb;

import entity.BookingHotels;
import entity.City;
import entity.Country;
import entity.Hotels;
import entity.Location;
import entity.PackageItineraryDays;
import entity.State;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.Collection;

/**
 *
 * @author TUF
 */
@Stateless
public class AdminBean implements AdminBeanLocal {
     @PersistenceContext(unitName="tourpu")
     EntityManager em;
     @Override
    public void addCountry(String countryName) {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
          Country c = new Country();
        c.setCountryName(countryName);
        em.persist(c);
    
    }

    @Override
    public void updateCountry(Integer countryId, String countryName) {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        Country c = em.find(Country.class, countryId);
        c.setCountryName(countryName);
        em.merge(c);
    }

    @Override
    public void removeCountry(Integer countryId) {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        Country c = em.find(Country.class, countryId);
        em.remove(c);
    
    }
    @Override
    public void addStateToCountry(String stateName, Integer countryId) {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
         Country c = em.find(Country.class, countryId);
        State s = new State();
        s.setStateName(stateName);
        s.setCountryId(c);
        Collection<State> states = c.getStateCollection();
        states.add(s);
        c.setStateCollection(states);
        em.persist(s);
        em.merge(c);
    
    }

    @Override
    public void updateStateInCountry(Integer stateId, String stateName, Integer countryId) {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        Country c = em.find(Country.class, countryId);
        State s = em.find(State.class, stateId);
        s.setStateName(stateName);
        s.setCountryId(c);
        em.merge(s);
    
    }

    @Override
    public Collection<State> getStatesByCountry(Integer countryId) {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        return em.createQuery("SELECT s FROM State s WHERE s.countryId.countryId = :cid", State.class)
                 .setParameter("cid", countryId)
                 .getResultList();
    }

    @Override
    public void removeStateFromCountry(Integer stateId, Integer countryId) {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    
         Country c = em.find(Country.class, countryId);
        State s = em.find(State.class, stateId);
        Collection<State> states = c.getStateCollection();
        if (states.contains(s)) {
            states.remove(s);
            c.setStateCollection(states);
            em.remove(s);
            em.merge(c);
        }
    }

    @Override
    public void addCityToState(String cityName, Integer stateId) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void updateCityInState(Integer cityId, String cityName, Integer stateId) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Collection<City> getCitiesByState(Integer stateId) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void removeCityFromState(Integer cityId, Integer stateId) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void addLocationToCity(String locationName, Integer cityId) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void updateLocationInCity(Integer locationId, String locationName, Integer cityId) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Collection<Location> getLocationsByCity(Integer cityId) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void removeLocationFromCity(Integer locationId, Integer cityId) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void addHotelToLocation(String hotelName, String rating, String description, String img, Integer locationId) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void updateHotelInLocation(Integer hotelId, String hotelName, String rating, String description, String img, Integer locationId) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Collection<Hotels> getHotelsByLocation(Integer locationId) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void removeHotelFromLocation(Integer hotelId, Integer locationId) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void addItineraryToPackage(Integer packageId, int day, String title, String desc, Integer locationId, int hasNightStay) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void updateItineraryInPackage(Integer itineraryId, int day, String title, String desc, Integer locationId, int hasNightStay, Integer packageId) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Collection<PackageItineraryDays> getItinerariesByPackage(Integer packageId) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void removeItineraryFromPackage(Integer itineraryId, Integer packageId) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void addBookingHotelToBooking(Integer bookingId, Integer hotelId, Integer mealPlanId, Integer roomTypeId, int nights, int priceAdult, int priceChild) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void updateBookingHotelInBooking(Integer bookingHotelId, Integer bookingId, Integer hotelId, Integer mealPlanId, Integer roomTypeId, int nights, int priceAdult, int priceChild) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Collection<BookingHotels> getBookingHotelsByBooking(Integer bookingId) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void removeBookingHotelFromBooking(Integer bookingHotelId, Integer bookingId) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    
    
}
