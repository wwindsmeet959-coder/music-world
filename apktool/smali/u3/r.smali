.class public final Lu3/r;
.super Lu3/L;
.source "SourceFile"


# instance fields
.field public e:Lu3/L;


# direct methods
.method public constructor <init>(Lu3/L;)V
    .locals 1

    const-string v0, "delegate"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lu3/r;->e:Lu3/L;

    return-void
.end method


# virtual methods
.method public final a()Lu3/L;
    .locals 1

    iget-object v0, p0, Lu3/r;->e:Lu3/L;

    invoke-virtual {v0}, Lu3/L;->a()Lu3/L;

    move-result-object v0

    return-object v0
.end method

.method public final b()Lu3/L;
    .locals 1

    iget-object v0, p0, Lu3/r;->e:Lu3/L;

    invoke-virtual {v0}, Lu3/L;->b()Lu3/L;

    move-result-object v0

    return-object v0
.end method

.method public final c()J
    .locals 2

    iget-object v0, p0, Lu3/r;->e:Lu3/L;

    invoke-virtual {v0}, Lu3/L;->c()J

    move-result-wide v0

    return-wide v0
.end method

.method public final d(J)Lu3/L;
    .locals 1

    iget-object v0, p0, Lu3/r;->e:Lu3/L;

    invoke-virtual {v0, p1, p2}, Lu3/L;->d(J)Lu3/L;

    move-result-object p1

    return-object p1
.end method

.method public final e()Z
    .locals 1

    iget-object v0, p0, Lu3/r;->e:Lu3/L;

    invoke-virtual {v0}, Lu3/L;->e()Z

    move-result v0

    return v0
.end method

.method public final f()V
    .locals 1

    iget-object v0, p0, Lu3/r;->e:Lu3/L;

    invoke-virtual {v0}, Lu3/L;->f()V

    return-void
.end method

.method public final g(JLjava/util/concurrent/TimeUnit;)Lu3/L;
    .locals 1

    const-string v0, "unit"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Lu3/r;->e:Lu3/L;

    invoke-virtual {v0, p1, p2, p3}, Lu3/L;->g(JLjava/util/concurrent/TimeUnit;)Lu3/L;

    move-result-object p1

    return-object p1
.end method
