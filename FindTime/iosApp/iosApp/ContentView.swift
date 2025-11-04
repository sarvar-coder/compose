import SwiftUI

struct ContentView: View {
    @StateObject private var timezoneItems = TimezoneItems()
    
    var body: some View {
        TabView {
            Tab("Time Zones", systemImage: "network") {
                TimezoneView()
            }
            Tab("Find Meeting", systemImage: "magnifying") {
                FindMeeting()
            }
        }
        .tint(.white)
        .environmentObject(timezoneItems)
    }
    
}

#Preview {
    ContentView()
}

