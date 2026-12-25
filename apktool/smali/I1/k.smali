.class public final LI1/k;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lu3/v;

.field public final b:LI1/h;


# direct methods
.method public constructor <init>(JLX2/d;Lu3/v;Lu3/z;)V
    .locals 7

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p4, p0, LI1/k;->a:Lu3/v;

    new-instance v6, LI1/h;

    move-object v0, v6

    move-wide v1, p1

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    invoke-direct/range {v0 .. v5}, LI1/h;-><init>(JLX2/d;Lu3/v;Lu3/z;)V

    iput-object v6, p0, LI1/k;->b:LI1/h;

    return-void
.end method
