.class public final Lv/E;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LT/s;

.field public final b:Lv/Q;

.field public c:LI0/h;


# direct methods
.method public constructor <init>(LT/s;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv/E;->a:LT/s;

    new-instance p1, Lv/Q;

    invoke-direct {p1}, Lv/Q;-><init>()V

    iput-object p1, p0, Lv/E;->b:Lv/Q;

    return-void
.end method
