.class public final LI0/r;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final c:LI0/q;


# instance fields
.field public final a:LI0/h;

.field public final b:LV2/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, LQ2/t;->d:LQ2/t;

    new-instance v1, LI0/q;

    invoke-direct {v1, v0}, Lu2/a;-><init>(Lu2/h;)V

    sput-object v1, LI0/r;->c:LI0/q;

    return-void
.end method

.method public constructor <init>(LI0/h;)V
    .locals 2

    sget-object v0, Lu2/j;->d:Lu2/j;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LI0/r;->a:LI0/h;

    sget-object p1, LL0/i;->a:LR2/d;

    sget-object v1, LI0/r;->c:LI0/q;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1, p1}, Lf/b;->n(Lu2/g;Lu2/i;)Lu2/i;

    move-result-object p1

    invoke-interface {p1, v0}, Lu2/i;->z(Lu2/i;)Lu2/i;

    move-result-object p1

    new-instance v0, LQ2/m0;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LQ2/Z;-><init>(LQ2/X;)V

    invoke-interface {p1, v0}, Lu2/i;->z(Lu2/i;)Lu2/i;

    move-result-object p1

    invoke-static {p1}, LQ2/y;->a(Lu2/i;)LV2/c;

    move-result-object p1

    iput-object p1, p0, LI0/r;->b:LV2/c;

    return-void
.end method
