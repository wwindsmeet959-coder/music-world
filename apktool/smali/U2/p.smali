.class public final LU2/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu2/i;


# instance fields
.field public final synthetic d:Lu2/i;

.field public final e:Ljava/lang/Throwable;


# direct methods
.method public constructor <init>(Ljava/lang/Throwable;Lu2/i;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LU2/p;->d:Lu2/i;

    iput-object p1, p0, LU2/p;->e:Ljava/lang/Throwable;

    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Object;LD2/e;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LU2/p;->d:Lu2/i;

    invoke-interface {v0, p1, p2}, Lu2/i;->A(Ljava/lang/Object;LD2/e;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final f(Lu2/h;)Lu2/g;
    .locals 1

    iget-object v0, p0, LU2/p;->d:Lu2/i;

    invoke-interface {v0, p1}, Lu2/i;->f(Lu2/h;)Lu2/g;

    move-result-object p1

    return-object p1
.end method

.method public final k(Lu2/h;)Lu2/i;
    .locals 1

    iget-object v0, p0, LU2/p;->d:Lu2/i;

    invoke-interface {v0, p1}, Lu2/i;->k(Lu2/h;)Lu2/i;

    move-result-object p1

    return-object p1
.end method

.method public final z(Lu2/i;)Lu2/i;
    .locals 1

    iget-object v0, p0, LU2/p;->d:Lu2/i;

    invoke-interface {v0, p1}, Lu2/i;->z(Lu2/i;)Lu2/i;

    move-result-object p1

    return-object p1
.end method
