.class public final Lp/t;
.super Lu0/n;
.source "SourceFile"


# instance fields
.field public s:Lp/q;

.field public t:F

.field public u:Lc0/p;

.field public v:Lx/d;

.field public final w:LZ/c;


# direct methods
.method public constructor <init>(FLc0/p;Lx/d;)V
    .locals 0

    invoke-direct {p0}, Lu0/n;-><init>()V

    iput p1, p0, Lp/t;->t:F

    iput-object p2, p0, Lp/t;->u:Lc0/p;

    iput-object p3, p0, Lp/t;->v:Lx/d;

    new-instance p1, LA/J;

    const/16 p2, 0x15

    invoke-direct {p1, p2, p0}, LA/J;-><init>(ILjava/lang/Object;)V

    new-instance p2, LZ/c;

    new-instance p3, LZ/d;

    invoke-direct {p3}, LZ/d;-><init>()V

    invoke-direct {p2, p3, p1}, LZ/c;-><init>(LZ/d;LD2/c;)V

    invoke-virtual {p0, p2}, Lu0/n;->I0(Lu0/m;)V

    iput-object p2, p0, Lp/t;->w:LZ/c;

    return-void
.end method
