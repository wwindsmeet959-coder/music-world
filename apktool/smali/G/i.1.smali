.class public final LG/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LF/z;


# static fields
.field public static final a:LG/i;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LG/i;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LG/i;->a:LG/i;

    return-void
.end method


# virtual methods
.method public final a(LJ/p;)LF/h;
    .locals 2

    const v0, -0x1157ee36

    invoke-virtual {p1, v0}, LJ/p;->V(I)V

    sget-object v0, LG/A;->a:LF/h;

    const/4 v1, 0x0

    invoke-virtual {p1, v1}, LJ/p;->q(Z)V

    return-object v0
.end method

.method public final b(LJ/p;)J
    .locals 3

    const v0, -0x6df157d1

    invoke-virtual {p1, v0}, LJ/p;->V(I)V

    sget-object v0, LG/j;->a:LJ/z;

    invoke-virtual {p1, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc0/u;

    iget-wide v0, v0, Lc0/u;->a:J

    const/4 v2, 0x0

    invoke-virtual {p1, v2}, LJ/p;->q(Z)V

    return-wide v0
.end method
