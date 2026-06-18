/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/SessionLocal.java to edit this template
 */
package ejb;

import entity.BookingHotels;
import entity.Bookings;
import entity.City;
import entity.Country;
import entity.Hotels;
import entity.ItenarySchedule;
import entity.Location;
import entity.MealPlans;
import entity.PacakgePoints;
import entity.PackageItineraryDays;
import entity.PackagePricing;
import entity.Packages;
import entity.RoomTypes;
import entity.State;
import jakarta.ejb.Local;
import java.util.Collection;

/**
 *
 * @author TUF
 */
@Local
public interface AdminBeanLocal {
     // ---------------------- COUNTRY ----------------------
//    Collection<Country> getAllCountries();
 void addCountry(String countryName);
 void updateCountry(Integer countryId, String countryName);
  void removeCountry(Integer countryId);
//    Country findCountryById(Integer countryId);
//    Collection<Country> findCountryByName(String name);
//
//    // ---------------------- STATE ----------------------
//    Collection<State> getAllStates();
//    void addState(String stateName, Integer countryId);
//    void updateState(Integer stateId, String stateName, Integer countryId);
//    void removeState(Integer stateId);
//    Collection<State> findStateByName(String name);
//    Collection<State> findStateByCountry(Integer countryId);
//    // ---------------------- CITY ----------------------
//    Collection<City> getAllCities();
//    void addCity(String cityName, Integer stateId);
//    void updateCity(Integer cityId, String cityName, Integer stateId);
//    void removeCity(Integer cityId);
//      Collection<City> findCityByName(String cityName);
//    Collection<City> findCityByState(Integer stateId);
//
//    // ---------------------- LOCATION ----------------------
//    Collection<Location> getAllLocations();
//    void addLocation(String name, Integer cityId);
//    void updateLocation(Integer locationId, String name, Integer cityId);
//    void removeLocation(Integer locationId);
//     Collection<Location> findLocationByCity(Integer cityId);
//    Collection<Location> findLocationByName(String name);
//
//    // ---------------------- HOTELS ----------------------
//    Collection<Hotels> getAllHotels();
//    void addHotel(String hotelName, String rating, Integer locationId, String description, String img);
//    void updateHotel(Integer hotelId, String hotelName, String rating, Integer locationId, String description, String img);
//    void removeHotel(Integer hotelId);
//     Collection<Hotels> findHotelsByLocation(Integer locationId);
//    Collection<Hotels> findHotelsByName(String hotelName);
//
//    // ---------------------- ROOM TYPES ----------------------
//    Collection<RoomTypes> getAllRoomTypes();
//    void addRoomType(String typeName, String bedType, int maxAdult, int maxChild, int rate);
//    void updateRoomType(Integer roomTypeId, String typeName, String bedType, int maxAdult, int maxChild, int rate);
//    void removeRoomType(Integer roomTypeId);
//      RoomTypes findRoomTypeById(Integer roomTypeId);
//    Collection<RoomTypes> findRoomTypeByName(String typeName);
//
//    // ---------------------- MEAL PLANS ----------------------
//    Collection<MealPlans> getAllMealPlans();
//    void addMealPlan(String code, String description, int rate);
//    void updateMealPlan(Integer mealId, String code, String description, int rate);
//    void removeMealPlan(Integer mealId);
//      MealPlans findMealPlanById(Integer mealId);
//    Collection<MealPlans> findMealPlanByCode(String code);
//
//    // ---------------------- PACKAGES ----------------------
//    Collection<Packages> getAllPackages();
//    void addPackage(String name, String shortDesc, String desc, String highlights, int nights, int days, String note, String img);
//    void updatePackage(Integer packageId, String name, String shortDesc, String desc, String highlights, int nights, int days, String note, String img);
//    void removePackage(Integer packageId);
//     Collection<Packages> findPackageByName(String name);
//      Collection<Packages> findPackageById(Integer packageId);
//
//    // ---------------------- PACKAGE ITINERARY DAYS ----------------------
//    Collection<PackageItineraryDays> getAllItineraries();
//    Collection<PackageItineraryDays> getItineraryByPackage(Integer packageId);
//    void addItinerary(Integer packageId, int dayNumber, String title, String description, Integer locationId, int hasNightStay);
//    void updateItinerary(Integer itineraryId, int dayNumber, String title, String description, Integer locationId, int hasNightStay);
//    void removeItinerary(Integer itineraryId);
//       PackageItineraryDays findItineraryById(Integer itineraryId);
//
//    // ---------------------- PACKAGE PRICING ----------------------
//    Collection<PackagePricing> getAllPackagePricing();
//    Collection<PackagePricing> getPricingByPackage(Integer packageId);
//    void addPackagePricing(Integer packageId, String occupantType, String starRating, Integer roomTypeId, long pricePerPerson);
//    void updatePackagePricing(Integer priceId, Integer packageId, String occupantType, String starRating, Integer roomTypeId, long pricePerPerson);
//    void removePackagePricing(Integer priceId);
//     PackagePricing findPackagePricingById(Integer priceId);
//
//    // ---------------------- PACKAGE POINTS ----------------------
//    Collection<PacakgePoints> getAllPackagePoints();
//    Collection<PacakgePoints> getPointsByPackage(Integer packageId);
//    void addPackagePoint(Integer packageId, String pointType, Integer locationId, String address, String timeWindow);
//    void updatePackagePoint(Integer pointId, Integer packageId, String pointType, Integer locationId, String address, String timeWindow);
//    void removePackagePoint(Integer pointId);
//     PacakgePoints findPackagePointById(Integer pointId);
//
//    // ---------------------- ITENARY SCHEDULE ----------------------
//    Collection<ItenarySchedule> getAllItenarySchedules();
//    Collection<ItenarySchedule> getItenaryByPackage(Integer packageId);
//    void addItenarySchedule(Integer packageId, int day, String details);
//    void updateItenarySchedule(Integer transportId, Integer packageId, int day, String details);
//    void removeItenarySchedule(Integer transportId);
//      ItenarySchedule findItenaryById(Integer transportId);
//
//    // ---------------------- BOOKINGS ----------------------
//    Collection<Bookings> getAllBookings();
//    Collection<Bookings> getBookingsByPackage(Integer packageId);
//    void updateBookingStatus(Integer bookingId, String status); // e.g. CONFIRMED / CANCELLED
//    void removeBooking(Integer bookingId);
//      Bookings findBookingById(Integer bookingId);
//
//    // ---------------------- BOOKING HOTELS ----------------------
//    Collection<BookingHotels> getAllBookingHotels();
//    Collection<BookingHotels> getBookingHotelsByBooking(Integer bookingId);
//    void addBookingHotel(Integer bookingId, int dayNumber, Integer hotelId, Integer mealPlanId, Integer roomTypeId, int nights, int priceAdult, int priceChild);
//    void updateBookingHotel(Integer bookingHotelId, int dayNumber, Integer hotelId, Integer mealPlanId, Integer roomTypeId, int nights, int priceAdult, int priceChild);
//    void removeBookingHotel(Integer bookingHotelId);
//      BookingHotels findBookingHotelById(Integer bookingHotelId);
    
    
     // COUNTRY → STATE
    void addStateToCountry(String stateName, Integer countryId);
    void updateStateInCountry(Integer stateId, String stateName, Integer countryId);
    Collection<State> getStatesByCountry(Integer countryId);
    void removeStateFromCountry(Integer stateId, Integer countryId);

    // STATE → CITY
    void addCityToState(String cityName, Integer stateId);
    void updateCityInState(Integer cityId, String cityName, Integer stateId);
    Collection<City> getCitiesByState(Integer stateId);
    void removeCityFromState(Integer cityId, Integer stateId);

    // CITY → LOCATION
    void addLocationToCity(String locationName, Integer cityId);
    void updateLocationInCity(Integer locationId, String locationName, Integer cityId);
    Collection<Location> getLocationsByCity(Integer cityId);
    void removeLocationFromCity(Integer locationId, Integer cityId);

    // LOCATION → HOTEL
    void addHotelToLocation(String hotelName, String rating, String description, String img, Integer locationId);
    void updateHotelInLocation(Integer hotelId, String hotelName, String rating, String description, String img, Integer locationId);
    Collection<Hotels> getHotelsByLocation(Integer locationId);
    void removeHotelFromLocation(Integer hotelId, Integer locationId);

    // PACKAGE → ITINERARY
    void addItineraryToPackage(Integer packageId, int day, String title, String desc, Integer locationId, int hasNightStay);
    void updateItineraryInPackage(Integer itineraryId, int day, String title, String desc, Integer locationId, int hasNightStay, Integer packageId);
    Collection<PackageItineraryDays> getItinerariesByPackage(Integer packageId);
    void removeItineraryFromPackage(Integer itineraryId, Integer packageId);

    // BOOKING → BOOKING HOTEL
    void addBookingHotelToBooking(Integer bookingId, Integer hotelId, Integer mealPlanId, Integer roomTypeId, int nights, int priceAdult, int priceChild);
    void updateBookingHotelInBooking(Integer bookingHotelId, Integer bookingId, Integer hotelId, Integer mealPlanId, Integer roomTypeId, int nights, int priceAdult, int priceChild);
    Collection<BookingHotels> getBookingHotelsByBooking(Integer bookingId);
    void removeBookingHotelFromBooking(Integer bookingHotelId, Integer bookingId);


}
