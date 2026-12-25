.class public final LQ2/t0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu2/g;
.implements Lu2/h;


# static fields
.field public static final d:LQ2/t0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LQ2/t0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LQ2/t0;->d:LQ2/t0;

    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Object;LD2/e;)Ljava/lang/Object;
    .locals 0

    invoke-interface {p2, p1, p0}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final f(Lu2/h;)Lu2/g;
    .locals 0

    invoke-static {p0, p1}, Lf/b;->i(Lu2/g;Lu2/h;)Lu2/g;

    move-result-object p1

    return-object p1
.end method

.method public final getKey()Lu2/h;
    .locals 0

    return-object p0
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
