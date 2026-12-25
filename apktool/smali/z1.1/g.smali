.class public final Lz1/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly1/b;


# instance fields
.field public final d:Landroid/content/Context;

.field public final e:Ljava/lang/String;

.field public final f:LC/l;

.field public final g:Lq2/n;

.field public h:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;LC/l;)V
    .locals 1

    const-string v0, "context"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "callback"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lz1/g;->d:Landroid/content/Context;

    iput-object p2, p0, Lz1/g;->e:Ljava/lang/String;

    iput-object p3, p0, Lz1/g;->f:LC/l;

    new-instance p1, Lp/K;

    const/16 p2, 0x12

    invoke-direct {p1, p2, p0}, Lp/K;-><init>(ILjava/lang/Object;)V

    invoke-static {p1}, Lq2/a;->d(LD2/a;)Lq2/n;

    move-result-object p1

    iput-object p1, p0, Lz1/g;->g:Lq2/n;

    return-void
.end method


# virtual methods
.method public final b()Ly1/a;
    .locals 2

    iget-object v0, p0, Lz1/g;->g:Lq2/n;

    invoke-virtual {v0}, Lq2/n;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lz1/f;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lz1/f;->b(Z)Ly1/a;

    move-result-object v0

    return-object v0
.end method

.method public final close()V
    .locals 2

    iget-object v0, p0, Lz1/g;->g:Lq2/n;

    iget-object v0, v0, Lq2/n;->e:Ljava/lang/Object;

    sget-object v1, Lq2/v;->a:Lq2/v;

    if-eq v0, v1, :cond_0

    iget-object v0, p0, Lz1/g;->g:Lq2/n;

    invoke-virtual {v0}, Lq2/n;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lz1/f;

    invoke-virtual {v0}, Lz1/f;->close()V

    :cond_0
    return-void
.end method
