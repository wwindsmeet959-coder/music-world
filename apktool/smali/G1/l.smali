.class public final synthetic LG1/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT2/g;
.implements LE2/h;


# instance fields
.field public final synthetic d:LG1/r;


# direct methods
.method public constructor <init>(LG1/r;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LG1/l;->d:LG1/r;

    return-void
.end method


# virtual methods
.method public final a()Lq2/e;
    .locals 8

    new-instance v7, LE2/a;

    const-string v6, "updateState(Lcoil/compose/AsyncImagePainter$State;)V"

    const/4 v2, 0x4

    const/4 v1, 0x2

    iget-object v4, p0, LG1/l;->d:LG1/r;

    const-class v3, LG1/r;

    const-string v5, "updateState"

    move-object v0, v7

    invoke-direct/range {v0 .. v6}, LE2/a;-><init>(IILjava/lang/Class;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    return-object v7
.end method

.method public final emit(Ljava/lang/Object;Lu2/d;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LG1/i;

    iget-object p2, p0, LG1/l;->d:LG1/r;

    invoke-virtual {p2, p1}, LG1/r;->k(LG1/i;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    instance-of v0, p1, LT2/g;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    instance-of v0, p1, LE2/h;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LG1/l;->a()Lq2/e;

    move-result-object v0

    check-cast p1, LE2/h;

    invoke-interface {p1}, LE2/h;->a()Lq2/e;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    :cond_0
    return v1
.end method

.method public final hashCode()I
    .locals 1

    invoke-virtual {p0}, LG1/l;->a()Lq2/e;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method
