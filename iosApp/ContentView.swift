import SwiftUI
import shared

struct ContentView: View {
    @State private var greeting: String = "Loading..."

    var body: some View {
        Text(greeting)
            .padding()
            .onAppear {
                greeting = Greeting().greet()
            }
    }
}
