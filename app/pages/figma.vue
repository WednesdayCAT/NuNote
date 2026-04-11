<template>
  <div class="fixed inset-0 overflow-y-auto bg-white z-50">
    <!-- Navigation -->
    <nav class="border-b border-gray-200">
      <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <div class="flex items-center justify-between h-16">
          <!-- Logo -->
          <div class="flex items-center gap-8">
            <NuxtLink to="/" class="flex items-center gap-2 text-gray-600 hover:text-gray-900">
              <UIcon name="i-heroicons-arrow-left" class="w-5 h-5" />
              <span class="text-sm font-medium">返回文章管理</span>
            </NuxtLink>
            <div class="flex items-center gap-2">
              <div class="w-8 h-8 bg-black rounded-full flex items-center justify-center">
                <span class="text-white font-bold text-sm">F</span>
              </div>
              <span class="font-semibold text-gray-900">Figma Clone</span>
            </div>
          </div>
          
          <!-- Nav Links -->
          <div class="hidden md:flex items-center gap-8">
            <a href="#" class="text-gray-600 hover:text-gray-900 text-sm font-medium">Products</a>
            <a href="#" class="text-gray-600 hover:text-gray-900 text-sm font-medium">Solutions</a>
            <a href="#" class="text-gray-600 hover:text-gray-900 text-sm font-medium">Community</a>
            <a href="#" class="text-gray-600 hover:text-gray-900 text-sm font-medium">Resources</a>
            <a href="#" class="text-gray-600 hover:text-gray-900 text-sm font-medium">Pricing</a>
          </div>
          
          <!-- Actions -->
          <div class="flex items-center gap-3">
            <UButton color="gray" variant="ghost" size="sm">Contact Sales</UButton>
            <UButton color="gray" variant="ghost" size="sm">Log in</UButton>
            <UButton color="black" size="sm" class="bg-black hover:bg-gray-800">Get started for free</UButton>
          </div>
        </div>
      </div>
    </nav>

    <!-- Hero Section -->
    <section class="pt-20 pb-32 overflow-hidden">
      <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <div class="grid lg:grid-cols-2 gap-12 items-center">
          <!-- Left Content -->
          <div class="max-w-xl">
            <h1 class="text-5xl lg:text-6xl font-bold text-gray-900 leading-tight mb-6">
              Think bigger.<br />
              <span class="text-gray-400">Build faster.</span>
            </h1>
            <p class="text-lg text-gray-600 mb-8 leading-relaxed">
              Figma helps design and development teams build great products, together.
            </p>
            <div class="flex flex-wrap gap-3">
              <UButton color="black" size="lg" class="bg-black hover:bg-gray-800 px-8">
                Get started for free
              </UButton>
              <UButton color="gray" variant="soft" size="lg">
                See plans
              </UButton>
            </div>
          </div>
          
          <!-- Right - Mockup -->
          <div class="relative">
            <div class="bg-gray-100 rounded-2xl p-6 shadow-2xl transform rotate-2 hover:rotate-0 transition-transform duration-500">
              <!-- Browser Chrome -->
              <div class="bg-white rounded-lg shadow-lg overflow-hidden">
                <div class="flex items-center gap-2 px-4 py-3 border-b border-gray-100">
                  <div class="flex gap-1.5">
                    <div class="w-3 h-3 rounded-full bg-red-400"></div>
                    <div class="w-3 h-3 rounded-full bg-yellow-400"></div>
                    <div class="w-3 h-3 rounded-full bg-green-400"></div>
                  </div>
                  <div class="flex-1 mx-4">
                    <div class="bg-gray-100 rounded-md px-3 py-1.5 text-xs text-gray-500 text-center">
                      figma.com/design/...
                    </div>
                  </div>
                </div>
                <!-- Mock Canvas -->
                <div class="p-6 bg-gray-50 min-h-[300px]">
                  <div class="grid grid-cols-3 gap-4">
                    <div v-for="i in 6" :key="i" class="bg-white rounded-lg p-4 shadow-sm border border-gray-100">
                      <div class="w-full h-20 bg-gradient-to-br from-purple-100 to-blue-100 rounded-md mb-3"></div>
                      <div class="h-2 bg-gray-200 rounded w-3/4 mb-2"></div>
                      <div class="h-2 bg-gray-100 rounded w-1/2"></div>
                    </div>
                  </div>
                </div>
              </div>
            </div>
            
            <!-- Floating Elements -->
            <div class="absolute -top-4 -right-4 bg-white rounded-lg shadow-lg p-3 border border-gray-100">
              <div class="flex items-center gap-2">
                <div class="w-8 h-8 bg-purple-100 rounded-full flex items-center justify-center">
                  <UIcon name="i-heroicons-user" class="w-4 h-4 text-purple-600" />
                </div>
                <div>
                  <div class="text-xs font-medium text-gray-900">Sarah is editing</div>
                  <div class="text-xs text-gray-500">2 minutes ago</div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </section>

    <!-- Logos Section -->
    <section class="py-12 border-t border-gray-100">
      <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <p class="text-center text-sm text-gray-500 mb-8">Trusted by teams at</p>
        <div class="flex flex-wrap justify-center items-center gap-12 opacity-50">
          <div v-for="brand in ['Microsoft', 'Slack', 'Zoom', 'Airbnb', 'Amazon']" :key="brand" 
               class="text-lg font-semibold text-gray-400">
            {{ brand }}
          </div>
        </div>
      </div>
    </section>

    <!-- Features Grid -->
    <section class="py-24 bg-gray-50">
      <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <div class="text-center max-w-3xl mx-auto mb-16">
          <h2 class="text-3xl font-bold text-gray-900 mb-4">Everything you need to design</h2>
          <p class="text-lg text-gray-600">Powerful features that help you create, collaborate, and deliver faster.</p>
        </div>
        
        <div class="grid md:grid-cols-3 gap-8">
          <div v-for="feature in features" :key="feature.title" 
               class="bg-white rounded-xl p-6 border border-gray-100 hover:shadow-lg transition-shadow">
            <div class="w-12 h-12 bg-gray-100 rounded-lg flex items-center justify-center mb-4">
              <UIcon :name="feature.icon" class="w-6 h-6 text-gray-700" />
            </div>
            <h3 class="text-lg font-semibold text-gray-900 mb-2">{{ feature.title }}</h3>
            <p class="text-gray-600 text-sm leading-relaxed">{{ feature.description }}</p>
          </div>
        </div>
      </div>
    </section>

    <!-- CTA Section -->
    <section class="py-24">
      <div class="max-w-4xl mx-auto px-4 sm:px-6 lg:px-8 text-center">
        <h2 class="text-4xl font-bold text-gray-900 mb-6">Start designing today</h2>
        <p class="text-lg text-gray-600 mb-8">Join millions of designers and teams who use Figma to create amazing products.</p>
        <UButton color="black" size="lg" class="bg-black hover:bg-gray-800 px-8">
          Get started for free
        </UButton>
      </div>
    </section>

    <!-- Footer -->
    <footer class="bg-gray-900 text-white py-16">
      <div class="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
        <div class="grid md:grid-cols-4 gap-8">
          <div>
            <div class="flex items-center gap-2 mb-4">
              <div class="w-8 h-8 bg-white rounded-full flex items-center justify-center">
                <span class="text-black font-bold text-sm">F</span>
              </div>
              <span class="font-semibold">Figma</span>
            </div>
            <p class="text-gray-400 text-sm">The collaborative interface design tool.</p>
          </div>
          <div v-for="section in footerLinks" :key="section.title">
            <h4 class="font-semibold mb-4">{{ section.title }}</h4>
            <ul class="space-y-2">
              <li v-for="link in section.links" :key="link">
                <a href="#" class="text-gray-400 hover:text-white text-sm transition">{{ link }}</a>
              </li>
            </ul>
          </div>
        </div>
        <div class="border-t border-gray-800 mt-12 pt-8 flex flex-wrap justify-between items-center gap-4">
          <p class="text-gray-500 text-sm">© 2024 Figma, Inc. All rights reserved.</p>
          <div class="flex gap-4">
            <UIcon name="i-heroicons-globe-alt" class="w-5 h-5 text-gray-400" />
            <UIcon name="i-heroicons-chat-bubble-left-right" class="w-5 h-5 text-gray-400" />
          </div>
        </div>
      </div>
    </footer>
    <!-- Close Button -->
    <button 
      @click="$router.push('/')" 
      class="fixed bottom-6 right-6 w-12 h-12 bg-gray-900 text-white rounded-full shadow-lg hover:bg-gray-800 flex items-center justify-center transition z-50"
      title="返回文章管理"
    >
      <UIcon name="i-heroicons-x-mark" class="w-6 h-6" />
    </button>
  </div>
</template>

<script setup lang="ts">
const features = [
  {
    icon: 'i-heroicons-pencil-square',
    title: 'Design',
    description: 'Create beautiful designs with our powerful vector editing tools and intuitive interface.'
  },
  {
    icon: 'i-heroicons-users',
    title: 'Collaborate',
    description: 'Work together in real-time with your team. See changes as they happen.'
  },
  {
    icon: 'i-heroicons-rocket-launch',
    title: 'Prototype',
    description: 'Turn your designs into interactive prototypes with advanced animation tools.'
  },
  {
    icon: 'i-heroicons-code-bracket',
    title: 'Developer Handoff',
    description: 'Get CSS, iOS, and Android code snippets with precise specifications.'
  },
  {
    icon: 'i-heroicons-squares-2x2',
    title: 'Design Systems',
    description: 'Build and maintain consistent design systems with shared components.'
  },
  {
    icon: 'i-heroicons-cloud',
    title: 'Cloud Based',
    description: 'Access your work from anywhere. Everything is saved in the cloud automatically.'
  }
]

const footerLinks = [
  {
    title: 'Product',
    links: ['Features', 'Design', 'Prototype', 'Dev Mode', 'Downloads']
  },
  {
    title: 'Resources',
    links: ['Blog', 'Best Practices', 'Colors', 'Support', 'Developers']
  },
  {
    title: 'Company',
    links: ['About', 'Careers', 'Terms', 'Privacy', 'Contact']
  }
]
</script>
