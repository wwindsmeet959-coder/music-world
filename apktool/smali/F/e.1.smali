.class public final LF/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LF/z;


# static fields
.field public static final a:LF/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LF/e;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LF/e;->a:LF/e;

    return-void
.end method


# virtual methods
.method public final a(LJ/p;)LF/h;
    .locals 4

    const v0, -0x61250617

    invoke-virtual {p1, v0}, LJ/p;->V(I)V

    sget-wide v0, Lc0/u;->b:J

    invoke-static {v0, v1}, Lc0/p;->x(J)F

    move-result v0

    float-to-double v0, v0

    const-wide/high16 v2, 0x3fe0000000000000L    # 0.5

    cmpl-double v0, v0, v2

    if-lez v0, :cond_0

    sget-object v0, LF/B;->b:LF/h;

    goto :goto_0

    :cond_0
    sget-object v0, LF/B;->c:LF/h;

    :goto_0
    const/4 v1, 0x0

    invoke-virtual {p1, v1}, LJ/p;->q(Z)V

    return-object v0
.end method

.method public final b(LJ/p;)J
    .locals 3

    const v0, 0x79b8960e

    invoke-virtual {p1, v0}, LJ/p;->V(I)V

    sget-wide v0, Lc0/u;->b:J

    invoke-static {v0, v1}, Lc0/p;->x(J)F

    const/4 v2, 0x0

    invoke-virtual {p1, v2}, LJ/p;->q(Z)V

    return-wide v0
.end method
