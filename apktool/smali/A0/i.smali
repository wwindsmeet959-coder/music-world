.class public final LA0/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LV/r;


# static fields
.field public static final d:LA0/i;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LA0/i;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LA0/i;->d:LA0/i;

    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Object;LD2/e;)Ljava/lang/Object;
    .locals 0

    invoke-interface {p2, p1, p0}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final I()F
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final f(Lu2/h;)Lu2/g;
    .locals 0

    invoke-static {p0, p1}, Lf/b;->i(Lu2/g;Lu2/h;)Lu2/g;

    move-result-object p1

    return-object p1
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
