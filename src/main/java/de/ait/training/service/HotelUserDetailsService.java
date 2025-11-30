package de.ait.training.service;
import de.ait.training.model.User;
import de.ait.training.security.HotelUserDetails;
import de.ait.training.repository.HotelUserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class HotelUserDetailsService implements  org.springframework.security.core.userdetails.UserDetailsService {

    private HotelUserRepository hotelUserRepository;
    public HotelUserDetailsService(HotelUserRepository hotelUserRepository) {
    this.hotelUserRepository = hotelUserRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User hotelUser = hotelUserRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Username not found" + username));
   return new HotelUserDetails(hotelUser);
    }
}
