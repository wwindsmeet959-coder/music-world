.class public final LI1/i;
.super Lu3/p;
.source "SourceFile"


# instance fields
.field public final e:LI1/b;

.field public f:Z


# direct methods
.method public constructor <init>(Lu3/H;LI1/b;)V
    .locals 0

    invoke-direct {p0, p1}, Lu3/p;-><init>(Lu3/H;)V

    iput-object p2, p0, LI1/i;->e:LI1/b;

    return-void
.end method


# virtual methods
.method public final O(Lu3/h;J)V
    .locals 1

    iget-boolean v0, p0, LI1/i;->f:Z

    if-eqz v0, :cond_0

    invoke-virtual {p1, p2, p3}, Lu3/h;->S(J)V

    return-void

    :cond_0
    :try_start_0
    invoke-super {p0, p1, p2, p3}, Lu3/p;->O(Lu3/h;J)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    const/4 p2, 0x1

    iput-boolean p2, p0, LI1/i;->f:Z

    iget-object p2, p0, LI1/i;->e:LI1/b;

    invoke-virtual {p2, p1}, LI1/b;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_0
    return-void
.end method

.method public final close()V
    .locals 2

    :try_start_0
    invoke-super {p0}, Lu3/p;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const/4 v1, 0x1

    iput-boolean v1, p0, LI1/i;->f:Z

    iget-object v1, p0, LI1/i;->e:LI1/b;

    invoke-virtual {v1, v0}, LI1/b;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_0
    return-void
.end method

.method public final flush()V
    .locals 2

    :try_start_0
    invoke-super {p0}, Lu3/p;->flush()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const/4 v1, 0x1

    iput-boolean v1, p0, LI1/i;->f:Z

    iget-object v1, p0, LI1/i;->e:LI1/b;

    invoke-virtual {v1, v0}, LI1/b;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_0
    return-void
.end method
