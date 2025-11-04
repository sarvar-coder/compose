//
//  TimezoneView.swift
//  iosApp
//
//  Created by Sarvar Boltaboyev on 03/11/25.
//

import Foundation
import SwiftUI
import sharedKit

struct TimezoneView: View {
    
    @EnvironmentObject private var timezoneItems: TimezoneItems
    
    private var timezoneHelper = TimeZoneHelperImpl()
    
    @State private var currentDate = Date()
    
    let timer = Timer.publish(every: 1000, on: .main, in: .common).autoconnect()
    
    @State private var showTimezoneDialog = false
    
    var body: some View {
        NavigationView {
            VStack {
                TimeCard(
                    timezone: timezoneHelper.currentTimeZone(),
                    time: timezoneHelper.currentTime(),
                    date: DateFormatter.short.string(from: currentDate))
                
                List {
                    ForEach(Array(timezoneItems.selectedTimezones), id: \.self) { timeZone in
                        NumberTimeCard(timezone: timeZone,
                                       time: timezoneHelper.getTime(timezoneId: timeZone),
                                       hours: "\(timezoneHelper.hoursFromTimeZone(otherTimeZoneId: timeZone)) hours from local",
                                       date: timezoneHelper.getDate(timezoneId: timeZone))
                        .withListModifier()
                    }
                    .onDelete(perform: deleteItems)
                }
                .listStyle(.plain)
                
            }
            .frame(alignment: Alignment.top)
            .onReceive(timer) { input in
                currentDate = input
            }
            .navigationTitle("World Clocks")
            .toolbar {
                ToolbarItem(placement: .topBarTrailing) {
                    Button {
                        showTimezoneDialog = true
                    } label: {
                        Image(systemName: "plus")
                            .frame(alignment: .trailing)
                            .foregroundColor(.black)
                    }
                }
            }
        }
        .fullScreenCover(isPresented: $showTimezoneDialog) {
            TimezoneDialog()
                .environmentObject(timezoneItems)
        }
    }
    func deleteItems(at offsets: IndexSet) {
        let timezoneArray = Array(timezoneItems.selectedTimezones)
        for index in offsets {
            let element = timezoneArray[index]
            timezoneItems.selectedTimezones.remove(element)
        }
    }
}
