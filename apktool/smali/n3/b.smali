.class public abstract Ln3/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu3/J;


# instance fields
.field public final d:Lu3/r;

.field public e:Z

.field public final synthetic f:Ll3/m;


# direct methods
.method public constructor <init>(Ll3/m;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ln3/b;->f:Ll3/m;

    new-instance v0, Lu3/r;

    iget-object p1, p1, Ll3/m;->d:Ljava/lang/Object;

    check-cast p1, Lu3/D;

    iget-object p1, p1, Lu3/D;->d:Lu3/J;

    invoke-interface {p1}, Lu3/J;->a()Lu3/L;

    move-result-object p1

    invoke-direct {v0, p1}, Lu3/r;-><init>(Lu3/L;)V

    iput-object v0, p0, Ln3/b;->d:Lu3/r;

    return-void
.end method


# virtual methods
.method public final a()Lu3/L;
    .locals 1

    iget-object v0, p0, Ln3/b;->d:Lu3/r;

    return-object v0
.end method

.method public final b()V
    .locals 5

    iget-object v0, p0, Ln3/b;->f:Ll3/m;

    iget v1, v0, Ll3/m;->a:I

    const/4 v2, 0x6

    if-ne v1, v2, :cond_0

    return-void

    :cond_0
    const/4 v3, 0x5

    if-ne v1, v3, :cond_1

    iget-object v1, p0, Ln3/b;->d:Lu3/r;

    iget-object v3, v1, Lu3/r;->e:Lu3/L;

    sget-object v4, Lu3/L;->d:Lu3/K;

    iput-object v4, v1, Lu3/r;->e:Lu3/L;

    invoke-virtual {v3}, Lu3/L;->a()Lu3/L;

    invoke-virtual {v3}, Lu3/L;->b()Lu3/L;

    iput v2, v0, Ll3/m;->a:I

    return-void

    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "state: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v0, v0, Ll3/m;->a:I

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public m(Lu3/h;J)J
    .locals 2

    iget-object v0, p0, Ln3/b;->f:Ll3/m;

    const-string v1, "sink"

    invoke-static {v1, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    :try_start_0
    iget-object v1, v0, Ll3/m;->d:Ljava/lang/Object;

    check-cast v1, Lu3/D;

    invoke-virtual {v1, p1, p2, p3}, Lu3/D;->m(Lu3/h;J)J

    move-result-wide p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-wide p1

    :catch_0
    move-exception p1

    iget-object p2, v0, Ll3/m;->c:Ljava/lang/Object;

    check-cast p2, Ll3/j;

    invoke-virtual {p2}, Ll3/j;->k()V

    invoke-virtual {p0}, Ln3/b;->b()V

    throw p1
.end method
