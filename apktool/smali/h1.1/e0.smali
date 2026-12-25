.class public final Lh1/e0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu2/g;


# instance fields
.field public final d:Lh1/e0;

.field public final e:Lh1/P;


# direct methods
.method public constructor <init>(Lh1/e0;Lh1/P;)V
    .locals 1

    const-string v0, "instance"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh1/e0;->d:Lh1/e0;

    iput-object p2, p0, Lh1/e0;->e:Lh1/P;

    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Object;LD2/e;)Ljava/lang/Object;
    .locals 0

    invoke-interface {p2, p1, p0}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final a(Lh1/P;)V
    .locals 1

    iget-object v0, p0, Lh1/e0;->e:Lh1/P;

    if-eq v0, p1, :cond_1

    iget-object v0, p0, Lh1/e0;->d:Lh1/e0;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lh1/e0;->a(Lh1/P;)V

    :cond_0
    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final f(Lu2/h;)Lu2/g;
    .locals 0

    invoke-static {p0, p1}, Lf/b;->i(Lu2/g;Lu2/h;)Lu2/g;

    move-result-object p1

    return-object p1
.end method

.method public final getKey()Lu2/h;
    .locals 1

    sget-object v0, Lh1/d0;->d:Lh1/d0;

    return-object v0
.end method

.method public final k(Lu2/h;)Lu2/i;
    .locals 0

    invoke-static {p0, p1}, Lf/b;->k(Lu2/g;Lu2/h;)Lu2/i;

    move-result-object p1

    return-object p1
.end method

.method public final z(Lu2/i;)Lu2/i;
    .locals 0

    invoke-static {p0, p1}, Lf/b;->n(Lu2/g;Lu2/i;)Lu2/i;

    move-result-object p1

    return-object p1
.end method
