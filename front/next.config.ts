import type { NextConfig } from "next";

const nextConfig: NextConfig = {
  async rewrites() {
    return [
      {
        source: "/((?!_next|api|favicon\\.ico).*)",
        destination: "/",
      },
    ];
  },
};

export default nextConfig;
