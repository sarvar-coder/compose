//
//  SearchBar.swift
//  iosApp
//
//  Created by Sarvar Boltaboyev on 03/11/25.
//

import Foundation
import SwiftUI

struct Searchbar: View {
    @Binding var text: String
    @State private var isEditing = false
    
    var body: some View {
        VStack {
            Spacer()
                .frame(height: 8)
            HStack {
                TextField("Search ...", text: Binding(get: {
                    text
                }, set: { newValue in
                    isEditing = true
                    text = newValue
                }))
                .padding(7)
                .padding(.horizontal, 25)
                .background(Color(.systemGray6))
                .cornerRadius(8)
                .overlay(
                    HStack {
                        Image(systemName: "magnifyingglass")
                            .foregroundColor(.gray)
                            .frame(minWidth: 0, maxWidth: .infinity, alignment: .leading)
                            .padding(.leading, 8)
                        
                        Button(
                            action: { self.text = "" },
                            label: {
                                Image(systemName: "multiply.circle.fill")
                                    .foregroundColor(.gray)
                                    .padding(.trailing, 8)
                            })
                        .opacity(isEditing ? 1 : 0)
                    }
                )
                .padding(.horizontal, 10)
                
                Button(
                    action: {
                        self.isEditing = false
                        self.text = ""
                    },
                    label: {
                        Text("Cancel")
                    })
                .opacity(isEditing ? 1 : 0)
                .padding(.trailing, 10)
                .transition(.move(edge: .trailing))
                .animation(.default, value: isEditing)
            }
        }
    }
}

struct Searchbar_Previews: PreviewProvider {
    static var previews: some View {
        Searchbar(text: .constant("Test"))
    }
}
