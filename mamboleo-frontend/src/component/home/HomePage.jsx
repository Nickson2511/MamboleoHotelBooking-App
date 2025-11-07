import React, { useState } from "react";
import RoomSearch from "../common/RoomSearch";
import RoomResult from "../common/RoomResult";




const HomePage = () => {
    const [roomSearchResults, setRoomSearchResults] = useState([]);

    const handleSearchResult = (results) => {
        setRoomSearchResults(results);
    }


    return (
        <div className="home">
            {/*Header, banner room section*/}
            <section>
                <header className="header-banner">
                    <img src="../../assets/images/hotel.webp" alt="Mamboleo Hotel" className="header-image" />
                    <div className="overlay"></div>
                    <div className="animated-texts overlay-content">
                        <h1>
                            Welcome to <span className="mamboleo-color">Mamboleo Hotel</span>
                        </h1><br />
                        <h3>Step into Heaven of Comfort and Care</h3>
                    </div>

                </header>
            </section>
            {/*SEARCH AVAILABLE ROOM SECTION*/}
            <RoomSearch handleSearchResult={handleSearchResult} />
            <RoomResult roomSearchResults={roomSearchResults} />
            <h4><a className="view-rooms-home" href="/rooms">All Rooms</a></h4>
            <h2 className="home-services">Services at <span className="mamboleo-color">Mamboleo Hotel</span> </h2>

            {/**Services section */}

            <section className="service-section">
                <div className="service-card">
                    <img src="../../assets/images/ac.png" alt="Air Conditioning" />
                    <div className="service-details">
                        <h3 className="service-title">Air Conditioning</h3>
                        <p className="service-description">Stay cool and comfortable thriughout your stay with our individually controlled in-room air conditioning.</p>

                    </div>
                </div>

                <div className="service-card">
                    <img src="../../assets/images/mini-bar.png" alt="Mini Bar" />
                    <div className="service-details">
                        <h3 className="service-title">Min Bar</h3>
                        <p className="service-description">Enjoy a convenient selection of beverages and snacks stocked in your room's mini bar with no additional cost.</p>

                    </div>
                </div>

                <div className="service-card">
                    <img src="../../assets/images/parking.png" alt="Parking" />
                    <div className="service-details">
                        <h3 className="service-title">Parking</h3>
                        <p className="service-description">We offer on-site parking for your convenience. Please inquire about various parking options if available.</p>

                    </div>
                </div>
                <div className="service-card">
                    <img src="../../assets/images/wifi.png" alt="WIFI" />
                    <div className="service-details">
                        <h3 className="service-title">WIFI</h3>
                        <p className="service-description">Stay connected throughout your stay with complimentary high-speed Wi-Fi access available in all guest rooms and public areas.</p>
                    </div>
                </div>
            </section>

            {/**Available rooms section */}

            <section>
            </section>

        </div>
    );
}


export default HomePage;

