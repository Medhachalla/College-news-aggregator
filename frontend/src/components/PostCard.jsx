export default function PostCard({ post }) {
  return (
    <article className="border border-gray-200 rounded-lg shadow-sm p-4 bg-white hover:shadow-md transition">
      <h3 className="text-lg font-semibold text-gray-900 mb-2">
        {post.title}
      </h3>
      <p className="text-gray-700 text-sm mb-3">
        {post.body?.slice(0, 200) ?? ""}...
      </p>
      <div className="text-xs text-gray-500">
        {post.fromScraper
          ? "📢 Official Announcement"
          : "🧑‍💻 User Post"}{" "}
        • {new Date(post.createdAt).toLocaleString()}
      </div>
    </article>
  );
}

