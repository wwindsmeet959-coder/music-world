.class public final synthetic LU1/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/PowerManager$OnThermalStatusChangedListener;


# instance fields
.field public final synthetic a:LU1/l;


# direct methods
.method public synthetic constructor <init>(LU1/l;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LU1/h;->a:LU1/l;

    return-void
.end method


# virtual methods
.method public final onThermalStatusChanged(I)V
    .locals 2

    iget-object p1, p0, LU1/h;->a:LU1/l;

    invoke-virtual {p1}, LU1/l;->a()LU1/a;

    move-result-object v0

    iget-object p1, p1, LU1/l;->d:LT2/Q;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x0

    invoke-virtual {p1, v1, v0}, LT2/Q;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    return-void
.end method
