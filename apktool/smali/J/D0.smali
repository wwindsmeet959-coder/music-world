.class public final LJ/D0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ/X;


# static fields
.field public static final d:LJ/D0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LJ/D0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LJ/D0;->d:LJ/D0;

    return-void
.end method


# virtual methods
.method public final A(Ljava/lang/Object;LD2/e;)Ljava/lang/Object;
    .locals 0

    invoke-interface {p2, p1, p0}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final c(LD2/c;Lu2/d;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LQ2/F;->a:LX2/e;

    sget-object v0, LV2/n;->a:LR2/d;

    new-instance v1, LJ/C0;

    const/4 v2, 0x0

    invoke-direct {v1, p1, v2}, LJ/C0;-><init>(LD2/c;Lu2/d;)V

    invoke-static {v0, v1, p2}, LQ2/y;->y(Lu2/i;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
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
