.class public final LR1/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LR1/d;


# instance fields
.field public final a:LG1/s;

.field public final b:LP1/j;


# direct methods
.method public constructor <init>(LG1/s;LP1/j;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LR1/c;->a:LG1/s;

    iput-object p2, p0, LR1/c;->b:LP1/j;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    iget-object v0, p0, LR1/c;->b:LP1/j;

    instance-of v1, v0, LP1/p;

    iget-object v2, p0, LR1/c;->a:LG1/s;

    if-eqz v1, :cond_0

    check-cast v0, LP1/p;

    iget-object v0, v0, LP1/p;->a:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_0

    :cond_0
    instance-of v1, v0, LP1/e;

    if-eqz v1, :cond_1

    check-cast v0, LP1/e;

    iget-object v0, v0, LP1/e;->a:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :goto_0
    return-void

    :cond_1
    new-instance v0, LB1/c;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0
.end method
