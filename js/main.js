const setArchiveOpen = function (open) {
  const nav = document.getElementById('topnav');
  if (!nav) {
    return;
  }
  nav.classList.toggle('archive-open', open);
  const toggle = nav.querySelector('.archive-toggle');
  if (toggle) {
    toggle.setAttribute('aria-expanded', open ? 'true' : 'false');
  }
};

const toggleArchive = function () {
  const nav = document.getElementById('topnav');
  setArchiveOpen(!(nav && nav.classList.contains('archive-open')));
};

const setNavOpen = function (open) {
  const nav = document.getElementById('topnav');
  if (!nav) {
    return;
  }
  nav.classList.toggle('open', open);
  const toggle = nav.querySelector('.nav-toggle');
  if (toggle) {
    toggle.setAttribute('aria-expanded', open ? 'true' : 'false');
  }
  if (!open) {
    setArchiveOpen(false);
  }
};

const toggleNav = function () {
  const nav = document.getElementById('topnav');
  setNavOpen(!(nav && nav.classList.contains('open')));
};

const closeNav = function () {
  setNavOpen(false);
};

document.addEventListener('keydown', function (e) {
  if (e.key !== 'Escape') {
    return;
  }
  const nav = document.getElementById('topnav');
  if (nav && nav.classList.contains('archive-open')) {
    // close the innermost menu first and give focus back to its button
    setArchiveOpen(false);
    const toggle = nav.querySelector('.archive-toggle');
    if (toggle) {
      toggle.focus();
    }
  } else {
    closeNav();
  }
});

// Clicking anywhere outside the archive menu closes it (desktop dropdown);
// clicking outside the whole nav closes the mobile panel too.
document.addEventListener('click', function (e) {
  const nav = document.getElementById('topnav');
  if (!nav) {
    return;
  }
  const archive = nav.querySelector('.archive');
  if (archive && !archive.contains(e.target)) {
    setArchiveOpen(false);
  }
  if (!nav.contains(e.target)) {
    setNavOpen(false);
  }
});

const locations = {
  tq: {link: {href: 'https://tq.co',
              alt: 'TQ - Singel 542'},
       coords: {lat: 52.3666451,
                long: 4.892396599999984}},
  cloudpirates: {link: {href: 'https://www.cloudpirates.nl',
                        alt: 'Cloud Pirates - Piet Heinkade 217'},
                 coords: {lat: 52.3758439,
                          long: 4.9238819}},
  wesopa: {link: {href: 'https://wesopa.nl/city/',
                  alt: 'City of Wesopa - Herengracht 23, Weesp'},
           coords: {lat: 52.3089306,
                    long: 5.0397913}}
};

const mapPopup = function(location) {
  return '<a href=\'' + location.link.href +'\' target=\'_blank\'>' + location.link.alt + '</a>';
};

const loadMap = function () {
  let locationMap = document.getElementById('location-map');
  if (!locationMap || typeof L === 'undefined') {
    return;
  }

  let locationConfig = locationMap.attributes['location'];
  if(!locationConfig) {
    return
  }

  let location = locations[locationConfig.value];
  let coords = [location.coords.lat, location.coords.long];

  locationMap.setAttribute('location-map', coords);
  let myMap = L.map('location-map', {
    scrollWheelZoom: false,
  });
  myMap.setView(coords, 17);
  L.tileLayer(
      'https://api.mapbox.com/styles/v1/gonzih/cixw9sqla002c2sn0a5uqu72s/tiles/256/{z}/{x}/{y}?access_token={accessToken}',
      {
        attribution: '&copy; <a href=\'http://openstreetmap.org\' target=\'_blank\'>OpenStreetMap</a>, <a href=\'http://creativecommons.org/licenses/by-sa/2.0/\' target=\'_blank\'>CC-BY-SA</a>, © <a href=\'http://mapbox.com\' target=\'_blank\'>Mapbox</a>',
        maxZoom: 18,
        accessToken: 'pk.eyJ1IjoiZ29uemloIiwiYSI6ImNpeHc1eDA0NjAwMmczMmw4MnR5b2p4eWsifQ.nrJj6lim59mVefvEwsiCgA'
      }).addTo(myMap);
  L.marker(coords)
    .addTo(myMap)
    .bindPopup(mapPopup(location));
};

loadMap();
