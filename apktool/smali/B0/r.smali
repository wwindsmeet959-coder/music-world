.class public abstract LB0/r;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LB0/t;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LB0/t;

    sget-object v1, LB0/p;->n:LB0/p;

    const-string v2, "TestTagsAsResourceId"

    const/4 v3, 0x0

    invoke-direct {v0, v2, v3, v1}, LB0/t;-><init>(Ljava/lang/String;ZLD2/e;)V

    sput-object v0, LB0/r;->a:LB0/t;

    return-void
.end method
