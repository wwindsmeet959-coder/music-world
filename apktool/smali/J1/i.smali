.class public final LJ1/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ1/f;


# instance fields
.field public final a:Lq2/n;

.field public final b:Lq2/n;

.field public final c:Z


# direct methods
.method public constructor <init>(Lq2/n;Lq2/n;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJ1/i;->a:Lq2/n;

    iput-object p2, p0, LJ1/i;->b:Lq2/n;

    iput-boolean p3, p0, LJ1/i;->c:Z

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;LP1/m;)LJ1/g;
    .locals 7

    check-cast p1, Landroid/net/Uri;

    invoke-virtual {p1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v0

    const-string v1, "http"

    invoke-static {v0, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p1}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v0

    const-string v1, "https"

    invoke-static {v0, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    new-instance v6, LJ1/l;

    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v1

    iget-object v3, p0, LJ1/i;->a:Lq2/n;

    iget-object v4, p0, LJ1/i;->b:Lq2/n;

    iget-boolean v5, p0, LJ1/i;->c:Z

    move-object v0, v6

    move-object v2, p2

    invoke-direct/range {v0 .. v5}, LJ1/l;-><init>(Ljava/lang/String;LP1/m;Lq2/n;Lq2/n;Z)V

    move-object p1, v6

    :goto_1
    return-object p1
.end method
