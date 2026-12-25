.class public final LB0/o;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lu0/D;

.field public final b:LB0/d;


# direct methods
.method public constructor <init>(Lu0/D;LB0/d;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LB0/o;->a:Lu0/D;

    iput-object p2, p0, LB0/o;->b:LB0/d;

    return-void
.end method


# virtual methods
.method public final a()LB0/n;
    .locals 5

    new-instance v0, LB0/i;

    invoke-direct {v0}, LB0/i;-><init>()V

    new-instance v1, LB0/n;

    const/4 v2, 0x0

    iget-object v3, p0, LB0/o;->b:LB0/d;

    iget-object v4, p0, LB0/o;->a:Lu0/D;

    invoke-direct {v1, v3, v2, v4, v0}, LB0/n;-><init>(LV/p;ZLu0/D;LB0/i;)V

    return-object v1
.end method
