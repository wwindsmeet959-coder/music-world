.class public abstract Lk1/d;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Landroidx/datastore/preferences/protobuf/I;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    sget-object v0, Landroidx/datastore/preferences/protobuf/z0;->f:Landroidx/datastore/preferences/protobuf/v0;

    sget-object v1, Landroidx/datastore/preferences/protobuf/z0;->h:Landroidx/datastore/preferences/protobuf/x0;

    invoke-static {}, Lk1/i;->x()Lk1/i;

    move-result-object v2

    new-instance v3, Landroidx/datastore/preferences/protobuf/I;

    invoke-direct {v3, v0, v1, v2}, Landroidx/datastore/preferences/protobuf/I;-><init>(Landroidx/datastore/preferences/protobuf/v0;Landroidx/datastore/preferences/protobuf/x0;Lk1/i;)V

    sput-object v3, Lk1/d;->a:Landroidx/datastore/preferences/protobuf/I;

    return-void
.end method
