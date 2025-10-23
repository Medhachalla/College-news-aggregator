export default function PostCard({ post }) {
  return (
    <article className="border border-gray-200 rounded-lg shadow-sm p-4 bg-white hover:shadow-md transition">
      <h3 className="text-lg font-semibold text-gray-900 mb-2">
        {post.title}
      </h3>
      <p className="text-gray-700 text-sm mb-3">
        {post.body?.slice(0, 300) ?? ""}{post.body && post.body.length > 300 ? "..." : ""}
      </p>

      <div className="flex items-center justify-between text-xs text-gray-500">
        <div>
          {post.fromScraper ? "📢 Official Announcement" : "🧑‍💻 User Post"}
          {post.clubId ? (
            <span> • <a href={`/clubs/${post.clubId}`} className="text-blue-600 hover:underline">Club</a></span>
          ) : null}
        </div>

        <div>
          {post.sourceUrl ? (
            <a className="text-blue-600 hover:underline" href={post.sourceUrl} target="_blank" rel="noreferrer">
              View source ↗
            </a>
          ) : (
            <span>{new Date(post.createdAt).toLocaleString()}</span>
          )}
        </div>
      </div>
    </article>
  );
}
